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
 * Stores the module percentage results of one student for one semester of one
 * year of study, and calculates the QCA of that semester. All semesters are
 * kept in a static list so they can be searched and saved to the CSV file.
 *
 * @author Annie Kambili Mzembe
 * @see Student
 * @see Term
 */

public class Semester {

	/** Year of study this semester belongs to, starting at 1. */
	private int year;
	/** Semester of the academic year (autumn or spring). */
	private Term term;
	/** ID of the student these results belong to. */
	private String studentID;
	/** Code of the programme the student was on when the results were recorded. */
	private String programme;
	/** Percentage result of each module, indexed by module code. */
	private Map<String, Double> moduleResults;

	/** All semesters of all students. This list is what is saved to the CSV file. */
	public static ArrayList<Semester> semesters = new ArrayList<>();

	/**
	 * Searches the semesters for those that match the given values.
	 *
	 * @param studentID ID of the student, or null for all students
	 * @param term      the semester to look for, or {@link Optional#empty()} for
	 *                  both semesters
	 * @param year      year of study, or null for all years
	 * @return the matching semesters, which is empty if there are none
	 */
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

	/**
	 * Creates a semester with an initially empty result map and adds it to the
	 * list of all semesters.
	 *
	 * @param year      year of study, starting at 1
	 * @param term      the semester of the academic year
	 * @param student   ID of the associated student
	 * @param programme code of the student's programme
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

	/**
	 * Returns the year of study.
	 *
	 * @return year of study, starting at 1
	 */
	public int getYear() {
		return year;
	}
	
	/**
	 * Returns the semester of the academic year.
	 *
	 * @return the term of this semester
	 */
	public Term getTerm() {
		return term;
	}

	/**
	 * Returns the associated student.
	 *
	 * @return the student, or null if there is no student with the stored ID
	 */
	public Student getStudent() {
		return Student.getStudent(studentID);
	}

	/**
	 * Returns an unmodifiable view of module percentage results.
	 *
	 * @return unmodifiable map from module code to percentage
	 */
	public Map<String, Double> getModuleResults() {
		return Collections.unmodifiableMap(moduleResults);
	}

	// Setters

	/**
	 * Adds or replaces the percentage result for a module.
	 *
	 * @param module module associated with the result
	 * @param grade  numerical percentage result, from 0 to 100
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

	/**
	 * Returns the semester details as readable text: the semester, the year, the
	 * student's name, the number of modules and the semester QCA.
	 *
	 * @return readable semester details
	 * @throws Exception if the details cannot be calculated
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

	/**
	 * Writes all semesters to the CSV file. Each semester becomes one line with
	 * its year, term, student ID, programme code and module results.
	 *
	 * @param writer the CSV writer to write to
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
	
	/**
	 * Reads one line of the CSV file and, if it is a semester, creates it and
	 * adds it to the list of semesters. Lines of other types are ignored.
	 *
	 * @param field one line of the CSV file
	 */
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
