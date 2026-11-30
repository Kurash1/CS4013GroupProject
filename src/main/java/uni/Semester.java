package uni;

import java.util.Map;
import java.util.Optional;

import db.CSVField;
import db.CSVWriter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

import view.*;

/**
 * Stores semester information and module percentage results for one student.
 * 
 * @see Student
 */

public class Semester {

	// Semester information
	private int year;
	private Term term;

	// Student associated with this semester
	private String studentID;
	private String programme;

	// Stores each module and its corresponding grade
	// References Module (Member 2) and Grades (Member 3)
	private Map<String, Double> moduleResults;

	public static ArrayList<Semester> semesters = new ArrayList<>();

	public static ArrayList<Semester> getSemesters(String studentID, Optional<Term> term, Integer year) {
		ArrayList<Semester> result = new ArrayList<>();

		for (Semester semester : semesters) {
			if (year != null && semester.year != year.intValue())
				continue;
			if (term.isPresent() && semester.term != term.get())
				continue;
			if (studentID != null && !semester.studentID.equals(studentID))
				continue;

			result.add(semester);
		}

		return result;
	}

	// Constructor
	/**
	 * Creates a semester with an initially empty result map.
	 * 
	 * @param semesterName semester name
	 * @param academicYear academic year
	 * @param student      associated student
	 */
	public Semester(int year, Term term, String student, String programme) {
		this.year = year;
		this.term = term;
		this.studentID = student;
		this.moduleResults = new HashMap<>();
		this.programme = programme;

		semesters.add(this);
	}

	// Getters

	public int getYear() {
		return year;
	}

	public Term getTerm() {
		return term;
	}

	/**
	 * Returns the associated student.
	 * 
	 * @return associated student
	 */
	public Student getStudent() {
		return Student.getStudent(studentID);
	}

	/**
	 * Returns an unmodifiable view of module percentage results.
	 * 
	 * @return unmodifiable module result map
	 */
	public Map<String, Double> getModuleResults() {
		return Collections.unmodifiableMap(moduleResults);
	}

	// Setters

	// Add a module and its corresponding grade
	/**
	 * Adds or replaces the percentage result for a module.
	 * 
	 * @param module module associated with the result
	 * @param grade  numerical percentage result
	 * @throws IllegalArgumentException if the module or grade is null or the
	 *                                  percentage is invalid
	 */
	public void addModuleResult(Module module, Double grade) {

		if (module == null || grade == null || !Grades.isValidPercentage(grade)) {
			throw new IllegalArgumentException(
					"Module and grade cannot be null.");
		}

		moduleResults.put(module.getCode(), grade);
	}

	// Calculate semester QCA
	/**
	 * Calculates the credit-weighted semester QCA, or zero if no credits are
	 * recorded.
	 * 
	 * @return credit-weighted semester QCA
	 * @throws IllegalStateException if credits are not positive or grade points are
	 *                               negative
	 */
	public double calculateSemesterQCA() {

		double totalGradePoints = 0.0;
		int totalCredits = 0;

		for (Map.Entry<String, Double> entry : moduleResults.entrySet()) {

			Module module = Module.getModule(entry.getKey());
			Double grade = entry.getValue();

			int credits = module.getCredits();
			double gradePoints = Grades.getQpv(grade);

			if (credits <= 0) {
				throw new IllegalStateException(
						"Module credits must be greater than zero.");
			}

			if (gradePoints < 0) {
				throw new IllegalStateException(
						"Grade points cannot be negative.");
			}

			totalGradePoints += credits * gradePoints;
			totalCredits += credits;
		}

		// Avoid division by zero if no results have been recorded
		if (totalCredits == 0) {
			return 0.0;
		}

		return totalGradePoints / totalCredits;
	}

	// Display semester information
	/**
	 * Returns semester details using permission-protected student names.
	 * 
	 * @param permissions caller permissions
	 * @return readable semester details
	 * @throws Exception if a required permission check or called operation fails
	 */
	public String displaySemesterDetails() throws Exception {

		return "Semester: " + term +
				"\nAcademic Year: " + year +
				"\nStudent: " + getStudent().getFirstName() +
				" " + getStudent().getLastName() +
				"\nNumber of Modules: " + moduleResults.size() +
				"\nSemester QCA: " + calculateSemesterQCA();
	}

	/*
	 * NOT SURE IF NEEDED:
	 * Repeat and link-in module requirements should primarily
	 * be managed by the Progression class (Member 3).
	 *
	 * Semester may need to reference this information when
	 * displaying or calculating a student’s academic results.
	 */

	public static void serialize(CSVWriter writer) {
		for (Semester semester : semesters) {
			writer.startObject("semester");
			writer.writeInt(semester.year);
			writer.writeString(semester.term.toString());
			writer.writeString(semester.studentID);
			writer.writeString(semester.programme);
			writer.writeMapStringDouble(semester.moduleResults);
			writer.endObject();
		}
	}

	public static void deserialize(CSVField field) {
		if (!field.getType().equals("semester"))
			return;

		Integer year = field.getInt(0);
		Term term = Term.valueOf(field.getString(1));
		String student = field.getString(2);
		String programme = field.getString(3);

		Semester semester = new Semester(year, term, student, programme);
		semester.moduleResults = field.getMapStringDouble(4);
	}
}
