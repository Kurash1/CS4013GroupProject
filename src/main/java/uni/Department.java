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
 */
public class Department {
	private String name;
	private ArrayList<String> programmeCodes;
	private ArrayList<String> moduleCodes;

	public static HashMap<String, Department> departments = new HashMap<String, Department>();

	public Department(String name) {
		this.name = name;
		this.programmeCodes = new ArrayList<String>();
		this.moduleCodes = new ArrayList<String>();
		departments.put(name, this);
	}

	public static Department getDepartment(String name) {
		return departments.getOrDefault(name, null);
	}

	public static Collection<Department> getDepartments() {
		return departments.values();
	}

	// Gets the department name.
	public String getName() {
		return name;
	}

	/** Renames the department and updates all known name-based references. */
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

	// Adds a programme code if not already present.
	public void addProgramme(String programmeCode) {
		if (!programmeCodes.contains(programmeCode)) {
			programmeCodes.add(programmeCode);
		}
	}

	// Adds a module code if not already present (same as programme above).
	public void addModule(String moduleCode) {
		if (!moduleCodes.contains(moduleCode)) {
			moduleCodes.add(moduleCode);
		}
	}

	// Following two ArrayList get their respective programme/module:
	public ArrayList<String> getProgrammeCodes() {
		return programmeCodes;
	}

	public ArrayList<String> getModuleCodes() {
		return moduleCodes;
	}

	/**
	 * Holds an exam board decision for one student using the progression rule.
	 * Uses the student's ID, the student's QCA and the number of failed modules.
	 * Returns a text with the board decision.
	 */
	public String holdExamBoard(String studentID, double qca, int failedModules) {
		Progression progression = new Progression(qca, failedModules);
		return "Exam Board - " + name + "\n" + "Student: " + studentID + "\n" + "QCA: "
				+ String.format("%.2f", qca) + "\n" + "Decision: " + progression.getStatus() + "\n"
				+ "Reason: " + progression.getReason();
	}

	public static void serialize(CSVWriter writer) {
		for (Department department : departments.values()) {
			writer.startObject("department");
			writer.writeString(department.name);
			writer.writeArrayList(department.programmeCodes);
			writer.writeArrayList(department.moduleCodes);
			writer.endObject();
		}
	}

	public static void deserialize(CSVField field) {
		if (field.getType().equals("department") == false)
			return;

		String name = field.getString(0);
		Department department = new Department(name);
		department.programmeCodes = field.getArrayList(1);
		department.moduleCodes = field.getArrayList(2);
	}

	@Override
	public String toString() {
		return "Department: " + name + "\n" + "Programmes: " + programmeCodes + "\n" + "Modules: "
				+ moduleCodes;
	}
}
