package ui.faculty;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Module;
import uni.Semester;
import uni.Student;
import uni.Term;
import view.Grades;

/**
 * Lets faculty look up the QCA of one semester for a student. It lists the
 * results recorded for that semester (percentage, grade, credits) and then the
 * credit-weighted semester QCA.
 *
 * @author Belén López Juárez
 * @see Semester#calculateSemesterQCA()
 * @see Grades
 */
public class SemesterQCAMenu implements IMenu {
	/** The department of the faculty member. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department of the logged-in faculty member
	 */
	public SemesterQCAMenu(Department department) {
		this.department = department;
	}

	/**
	 * Asks for a student, year and semester, prints the semester QCA and returns to
	 * the faculty menu.
	 */
	public void Open() {
		System.out.println("===== SEMESTER QCA =====");

		Student student = Input.getStudent();
		int year = Input.getInt("Year of study (1-8): ", 1, 8);
		System.out.println("1. Autumn");
		System.out.println("2. Spring");
		Term term = Input.getInt("Choice: ", 1, 2) == 1 ? Term.AUTUMN : Term.SPRING;

		ArrayList<Semester> semesters = Semester.getSemesters(student.getStudentID(), Optional.of(term), year);

		if (semesters.isEmpty() || semesters.get(0).getModuleResults().isEmpty()) {
			System.out.println("No results found for " + student.getFirstName() + " " + student.getLastName() + " in year " + year + ", " + term + ".");
			App.menu = new FacultyMenu(department);
			return;
		}

		// There should only be one semester per student, year and term.
		Semester semester = semesters.get(0);

		System.out.println("\nStudent: " + student.getFirstName() + " " + student.getLastName() + " (" + student.getStudentID() + ")");
		System.out.println("Year " + year + ", " + term);
		System.out.println();

		for (Map.Entry<String, Double> result : semester.getModuleResults().entrySet()) {
			Module module = Module.getModule(result.getKey());
			double percentage = result.getValue();
			String name = module == null ? result.getKey() + " (module no longer exists)"
					: module.toString();
			System.out.println(name + ": " + String.format("%.1f", percentage) + "% (" + Grades.getLetterGrade(percentage) + ")");
		}

		try {
			System.out.println("\nSemester QCA: " + String.format("%.2f", semester.calculateSemesterQCA()));
		} catch (RuntimeException e) {
			// For example a result for a module that has been deleted.
			System.out.println("\nSemester QCA could not be calculated: " + e.getMessage());
		}

		App.menu = new FacultyMenu(department);
	}
}
