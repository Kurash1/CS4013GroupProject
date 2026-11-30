package uni;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import db.*;
import uni.programmes.*;;

/**
 * Represents a programme of study, for example LM051 Computer Systems
 *
 * <p>
 * This class is abstract, which means we cannot create an object
 * directly from it. Each type of programme (Undergraduate,
 * Postgraduate or Research) has its own way of deciding the final award.
 * </p>
 * 
 * <p>
 * Award rules are from the UL Handbook of Academic Regulations 2026/27.
 * </p>
 *
 * @author Mursal Karimzada
 */
public abstract class Programme {

	/** Award result: QCA 3.30 or more (Handbook 2.6.2). */
	public static final String FIRST_CLASS = "First class honours";
	/** Award result: QCA 2.90 or more. */
	public static final String SECOND_CLASS_1 = "Second class honours grade 1 (2.1)";
	/** Award result: QCA 2.50 or more. */
	public static final String SECOND_CLASS_2 = "Second class honours grade 2 (2.2)";
	/** Award result: QCA 2.00 or more. */
	public static final String THIRD_CLASS = "Third class honours";
	/** Award result for research degrees and professional doctorates. */
	public static final String UNCLASSIFIED = "Awarded without classification";
	/** Award result when the QCA is too low. */
	public static final String NOT_ELIGIBLE = "Not eligible for award";

	// Shared by all programmes (static).
	public static HashMap<String, Programme> programmes = new HashMap<>();

	private String code;
	private String title;
	private String type;
	private String department;
	private int durationYears;
	private HashMap<String, ProgrammeModule> modules = new HashMap<>();

	/**
	 * Creates a programme without any modules. This is only used by subclasses.
	 *
	 * @param code          programme code
	 * @param title         title
	 * @param type          kind of programme, e.g. "UNDERGRADUATE"
	 * @param department    the department responsible for the programme
	 * @param durationYears How many years the programme lasts, from 1 to 8
	 * @throws IllegalArgumentException if a value is invalid or the code is
	 *                                  already used
	 */
	protected Programme(String code, String title, String type, String department,
			int durationYears) {
		if (code == null || code.trim().isEmpty() || title == null || title.trim().isEmpty()) {
			throw new IllegalArgumentException("Programme code and title are required");
		}
		if (department == null) {
			throw new IllegalArgumentException("Department is required");
		}
		if (Department.getDepartment(department) == null) {
			throw new IllegalArgumentException("No such department: " + department);
		}
		if (durationYears < 1 || durationYears > 8) {
			throw new IllegalArgumentException("Duration must be between 1 and 8 years");
		}
		if (getProgramme(code) != null) {
			throw new IllegalArgumentException("Programme already exists: " + code);
		}
		this.code = code.trim().toUpperCase();
		this.title = title.trim();
		this.type = type;
		this.department = department;
		this.durationYears = durationYears;
		programmes.put(this.code, this);
	}

	/** @return the name of the award, e.g. "Bachelor's Degree" */
	public abstract String getAwardType();

	/**
	 * Decide which award is given based on final cumulative QCA.
	 *
	 * @param qca the final cumulative QCA
	 * @return one of the award constants, e.g. FIRST_CLASS
	 */
	public abstract String classifyAward(double qca);

	/**
	 * The honours grades user bachelor's and taught master's degrees.
	 *
	 * @param qca the final cumulative QCA, 0.00 to 4.00
	 * @return the award result
	 */
	protected static String classifyHonours(double qca) {
		double rounded = roundQca(qca);
		if (rounded >= 3.30) {
			return FIRST_CLASS;
		} else if (rounded >= 2.90) {
			return SECOND_CLASS_1;
		} else if (rounded >= 2.50) {
			return SECOND_CLASS_2;
		} else if (rounded >= 2.00) {
			return THIRD_CLASS;
		}
		return NOT_ELIGIBLE;
	}

	/**
	 * Checks if the QCA is valid and rounds it to 2 decimal places.
	 *
	 * @param qca the QCA value
	 * @return the rounded QCA value
	 * @throws IllegalArgumentException if the value is not between 0.00 and 4.00
	 */
	protected static double roundQca(double qca) {
		if (Double.isNaN(qca) || qca < 0 || qca > 4) {
			throw new IllegalArgumentException("QCA must be between 0.00 and 4.00: " + qca);
		}
		return Math.round(qca * 100) / 100.0;
	}

	/** @return false; ResearchProgramme returns true */
	public boolean isResearch() {
		return false;
	}

	/** @return false; a structured PhD returns true */
	public boolean isStructured() {
		return false;
	}

	public void addModule(String module, int yearOfStudy, Term term) {
		addModule(module, yearOfStudy, term, false);
	}
	/**
	 * Adds a module to the programme.
	 *
	 * @param module      the module
	 * @param yearOfStudy the year the module is taken
	 * @param term        the semester the module is taken
	 * @throws IllegalArgumentException if a value is missing, the year is invalid
	 *                                  or the module is already added
	 */
	public void addModule(String module, int yearOfStudy, Term term, boolean optional) {
		// The ProgrammeModule constructor checks for missing values.
		ProgrammeModule entry = new ProgrammeModule(module, yearOfStudy, term, optional);
		if (yearOfStudy > durationYears) {
			throw new IllegalArgumentException("Year of study must be between 1 and "
					+ durationYears);
		}
		Module found = Module.getModule(module);
		if (found == null) {
			throw new IllegalArgumentException("No such module: " + module);
		}
		if (findModule(module) != null) {
			throw new IllegalArgumentException(found.getCode() + " is already in " + code);
		}
		modules.put(found.getCode(), entry);
	}

	/**
	 * Search for a module in this programme, ignoring case.
	 *
	 * @param moduleCode module code
	 * @return the entry, or null if the module is not on this programme
	 */
	public ProgrammeModule findModule(String moduleCode) {
		if (moduleCode == null) {
			return null;
		}
		return modules.getOrDefault(moduleCode.trim().toUpperCase(), null);
	}

	/** @return a copy of the list of module entries */
	public HashMap<String, ProgrammeModule> getModules() {
		return new HashMap<String, ProgrammeModule>(modules);
	}

	/** Updates the programme title. */
	public void setTitle(String title) {
		if (title == null || title.trim().isEmpty())
			throw new IllegalArgumentException("Title required");
		this.title = title.trim();
	}

	/** Updates duration without invalidating existing module years. */
	public void setDurationYears(int years) {
		if (years < 1 || years > 8)
			throw new IllegalArgumentException("Duration must be 1–8");
		for (ProgrammeModule entry : modules.values())
			if (entry.getYearOfStudy() > years)
				throw new IllegalArgumentException("Existing module exceeds duration");
		durationYears = years;
	}

	/** Transfers the programme and updates department membership. */
	public void setDepartment(String name) {
		Department next = Department.getDepartment(name);
		if (next == null)
			throw new IllegalArgumentException("Unknown department");
		Department old = getDepartment();
		if (old != null)
			old.getProgrammeCodes().remove(code);
		department = name;
		next.addProgramme(code);
	}

	/**
	 * Returns a derived list of students, avoiding duplicated persisted
	 * relationships.
	 */
	public java.util.ArrayList<Student> getStudents() {
		java.util.ArrayList<Student> result = new java.util.ArrayList<>();
		for (Student student : Student.students.values())
			if (code.equals(student.getProgrammeCode()))
				result.add(student);
		return result;
	}

	/** Updates a student's programme assignment. */
	public void addStudent(Student student) {
		student.setProgramme(code);
	}

	/** @return the programme code */
	public String getCode() {
		return code;
	}

	/** @return the title */
	public String getTitle() {
		return title;
	}

	/** @return the type of programme, e.g. "TAUGHT_MASTERS" */
	public String getType() {
		return type;
	}

	/** @return the department */
	public Department getDepartment() {
		return Department.getDepartment(department);
	}

	/** @return how many years the programe lasts */
	public int getDurationYears() {
		return durationYears;
	}

	/** Removes all programmes. Used before reloading and by the tests. */
	public static void clearAll() {
		programmes.clear();
	}

	public static Programme getProgramme(String code) {
		if (code == null) {
			return null;
		}
		return programmes.getOrDefault(code.trim().toUpperCase(), null);
	}

	/**
	 * Saved all programmes along with their module entries.
	 *
	 * @param writer the group's CSV writer
	 */
	public static void serialize(CSVWriter writer) {
		for (Programme p : programmes.values()) {
			writer.startObject("programme");
			writer.writeString(p.type);
			writer.writeString(p.code);
			writer.writeString(p.title);
			writer.writeString(p.department);
			writer.writeInt(p.durationYears);
			writer.writeString(String.valueOf(p.isStructured()));
			writer.endObject();
			for (ProgrammeModule pm : p.modules.values()) {
				writer.startObject("programmeModule");
				writer.writeString(p.code);
				writer.writeString(pm.getModule().getCode());
				writer.writeInt(pm.getYearOfStudy());
				writer.writeString(pm.getTerm().name());
				writer.writeString(String.valueOf(pm.isOptional()));
				writer.endObject();
			}
		}
	}

	/**
	 * Reads one line from the file and skiped records that are not programmes.
	 * Modules must be
	 * loaded first before loading the programmes that use them.
	 *
	 * @param field       one line of the data file
	 * @param departments departments stord by name; if one doesn not exist,
	 *                    it will be created and added to the map.
	 * 
	 * @throws IllegalArgumentException if a module entry referes to a programme
	 *                                  or module that does not exist
	 *                                  programme or module
	 */
	public static void deserialize(CSVField field) throws Exception {
		if (field.getType().equals("programme")) {
			loadProgramme(field);
		} else if (field.getType().equals("programmeModule")) {
			loadEntry(field);
		}
	}

	private static void loadProgramme(CSVField field) throws Exception {
		String type = field.getString(0);
		String code = field.getString(1);
		String departmentName = field.getString(3);

		Department department = Department.getDepartment(departmentName);
		if (department == null)
			throw new Exception();

		create(type, code, field.getString(2), department.getName(), field.getInt(4),
				Boolean.parseBoolean(field.getString(5)));
		department.addProgramme(code);
	}

	private static void loadEntry(CSVField field) {
		Programme programme = getProgramme(field.getString(0));
		Module module = Module.getModule(field.getString(1));
		if (programme == null || module == null) {
			throw new IllegalArgumentException("Unknown programme or module: "
					+ field.getString(0) + " " + field.getString(1));
		}
		boolean optional = field.hasField(4) && Boolean.parseBoolean(field.getString(4));
		programme.addModule(module.getCode(), field.getInt(2), Term.valueOf(field.getString(3)), optional);
	}

	/**
	 * Creates the right subclass for a type name.
	 *
	 * @param type          UNDERGRADUATE, TAUGHT_MASTERS,
	 *                      PROFESSIONAL_DOCTORATE, RESEARCH_MASTERS or PHD
	 * @param code          programme code
	 * @param title         title
	 * @param department    department
	 * @param durationYears length in years
	 * @param structured    true for a structured PhD
	 * @return the new programme
	 * @throws IllegalArgumentException if the type or a value is invalid
	 */
	public static Programme create(String type, String code, String title,
			String department, int durationYears,
			boolean structured) {
		if ("UNDERGRADUATE".equals(type)) {
			return new UndergraduateProgramme(code, title, department, durationYears);
		}
		if ("RESEARCH_MASTERS".equals(type) || "PHD".equals(type)) {
			return new ResearchProgramme(code, title, type, department, durationYears,
					structured);
		}
		return new PostgraduateProgramme(code, title, type, department, durationYears);
	}

	/**
	 * @return details, e.g. "LM051 Computer Systems (Bachelor's Degree, 4 years)"
	 */
	@Override
	public String toString() {
		String years = " years)";
		if (durationYears == 1) {
			years = " year)";
		}
		return code + " " + title + " (" + getAwardType() + ", " + durationYears + years;
	}
}
