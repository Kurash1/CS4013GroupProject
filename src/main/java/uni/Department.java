package uni;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import db.CSVField;
import db.CSVWriter;
import view.*;

/**
 * A university department. It stores its name plus the codes of its programmes
 * and modules, and can hold a simple exam board decision.
 * Programmes and modules are stored as codes (Strings) so this class does not
 * depend on Programme or Module.
 *
 * @author Belén López Juárez
 * @see Programme
 * @see Module
 */
public class Department {
	/** Name of the department, which is also its key in {@link #departments}. */
	private String name;
	/** Codes of the programmes run by this department. */
	private ArrayList<String> programmeCodes;
	/** Codes of the modules that belong to this department. */
	private ArrayList<String> moduleCodes;

	/** All departments, indexed by name. */
	public static HashMap<String, Department> departments = new HashMap<String, Department>();

	/**
	 * Creates a department with no programmes or modules and adds it to the list
	 * of all departments.
	 *
	 * @param name the full name of the department
	 */
	public Department(String name) {
		this.name = name;
		this.programmeCodes = new ArrayList<String>();
		this.moduleCodes = new ArrayList<String>();
		departments.put(name, this);
	}
	
	/**
	 * Finds a department by its name.
	 *
	 * @param name the full name of the department
	 * @return the department, or null if there is none with that name
	 */
	public static Department getDepartment(String name) {
		return departments.getOrDefault(name, null);
	}

	/**
	 * Returns all departments.
	 *
	 * @return the departments, in no particular order
	 */
	public static Collection<Department> getDepartments() {
		return departments.values();
	}

	/**
	 * Returns the department name.
	 *
	 * @return the full name of the department
	 */
	public String getName() {
		return name;
	}

	/**
	 * Renames the department and updates all known name-based references, which
	 * are the programmes of the department and the faculty users who belong to
	 * it.
	 *
	 * @param name the new name, which must not be empty
	 * @throws IllegalArgumentException if the name is null or empty, or another
	 *                                  department already has that name
	 */
	public void setName(String name) {
		if (name == null || name.trim().isEmpty())
			throw new IllegalArgumentException("Name required");
		name = name.trim();
		if (name.equals(this.name))
			return;
		if (departments.containsKey(name))
			throw new IllegalArgumentException("Department already exists");
		String old = this.name;
		departments.put(name, this);
		for (Programme p : Programme.programmes.values())
			if (p.getDepartment() == this)
				p.setDepartment(name);
		for (user.IUser u : user.IUser.users.values())
			if (u instanceof user.FacultyUser f && old.equals(f.getDepartmentName()))
				f.setDepartment(name);
		departments.remove(old);
		this.name = name;
	}

	/**
	 * Adds a programme code if not already present.
	 *
	 * @param programmeCode the code of the programme, for example "LM121"
	 */
	public void addProgramme(String programmeCode) {
		if (!programmeCodes.contains(programmeCode)) {
			programmeCodes.add(programmeCode);
		}
	}

	/**
	 * Adds a module code if not already present.
	 *
	 * @param moduleCode the code of the module, for example "CS4012"
	 */
	public void addModule(String moduleCode) {
		if (!moduleCodes.contains(moduleCode)) {
			moduleCodes.add(moduleCode);
		}
	}

	/**
	 * Returns the codes of the programmes of this department. The list itself is
	 * returned, not a copy, so changes to it change the department.
	 *
	 * @return the programme codes
	 */
	public ArrayList<String> getProgrammeCodes() {
		return programmeCodes;
	}

	/**
	 * Returns the codes of the modules of this department. The list itself is
	 * returned, not a copy, so changes to it change the department.
	 *
	 * @return the module codes
	 */
	public ArrayList<String> getModuleCodes() {
		return moduleCodes;
	}

	/**
	 * Holds an exam board decision for one student using the progression rule.
	 * Uses the student's ID, the student's QCA and the number of failed modules.
	 * Returns a text with the board decision.
	 *
	 * @param studentID     the ID of the student being reviewed
	 * @param qca           the student's QCA
	 * @param failedModules the number of modules the student failed
	 * @return text with the department, the student, the QCA, the decision
	 *         (progress or does not meet the standard) and the reason
	 * @see Progression
	 */
	public String holdExamBoard(String studentID, double qca, int failedModules) {
		Progression progression = new Progression(qca, failedModules);
		return "Exam Board - " + name + "\n" + "Student: " + studentID + "\n" + "QCA: "
				+ String.format("%.2f", qca) + "\n" + "Decision: " + progression.getStatus() + "\n"
				+ "Reason: " + progression.getReason();
	}

	/**
	 * Writes all departments to the CSV file. Each department becomes one line
	 * with its name, programme codes and module codes.
	 *
	 * @param writer the CSV writer to write to
	 */
	public static void serialize(CSVWriter writer) {
		for (Department department : departments.values()) {
			writer.startObject("department");
			writer.writeString(department.name);
			writer.writeArrayList(department.programmeCodes);
			writer.writeArrayList(department.moduleCodes);
			writer.endObject();
		}
	}

	/**
	 * Reads one line of the CSV file and, if it is a department, creates it and
	 * adds it to the list of departments. Lines of other types are ignored.
	 *
	 * @param field one line of the CSV file
	 */
	public static void deserialize(CSVField field) {
		if (field.getType().equals("department") == false)
			return;

		String name = field.getString(0);
		Department department = new Department(name);
		department.programmeCodes = field.getArrayList(1);
		department.moduleCodes = field.getArrayList(2);
	}

	/**
	 * Returns the department as readable text.
	 *
	 * @return the name, the programme codes and the module codes
	 */
	@Override
	public String toString() {
		return "Department: " + name + "\n" + "Programmes: " + programmeCodes + "\n" + "Modules: "
				+ moduleCodes;
	}
}
