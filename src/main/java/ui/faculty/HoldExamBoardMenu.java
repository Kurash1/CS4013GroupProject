package ui.faculty;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Programme;
import uni.Student;
import view.ResultsSummary;

/**
 * Lets a department hold an exam board for one student. The board reviews the
 * student's results for one year of study (or all years) and records the
 * progression decision produced by {@link Department#holdExamBoard}.
 *
 * <p>
 * Assumptions: an exam board only reviews students on programmes run by its own
 * department, and the decision is only shown, not stored.
 * </p>
 *
 * @author Belén López Juárez
 * @see ResultsSummary
 * @see Department#holdExamBoard(String, double, int)
 */
public class HoldExamBoardMenu implements IMenu {
	/** The department of the faculty member, which holds the exam board. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department holding the exam board
	 */
	public HoldExamBoardMenu(Department department) {
		this.department = department;
	}

	/**
	 * Asks for a student and a year, prints the exam board decision and returns to
	 * the faculty menu.
	 */
	public void Open() {
		System.out.println("===== EXAM BOARD =====");

		Student student = Input.getStudent();
		Programme programme = student.getProgramme();

		if (programme == null) {
			System.out.println(student.getFirstName() + " " + student.getLastName() + " is not registered on a programme.");
			App.menu = new FacultyMenu(department);
			return;
		}

		if (!programme.getDepartment().getName().equals(department.getName())) {
			System.out.println("This student is on " + programme.getCode() + ", which belongs to " + programme.getDepartment().getName() + ". Only that department can hold " + "their exam board.");
			App.menu = new FacultyMenu(department);
			return;
		}

		int year = Input.getInt("Year of study (1-8, 0 for all years): ", 0, 8);

		ResultsSummary summary = ResultsSummary.of(student.getStudentID(),
				year == 0 ? null : year);

		if (!summary.hasResults()) {
			System.out.println("No results found for " + student.getFirstName() + " " + student.getLastName() + (year == 0 ? "." : " in year " + year + "."));
			App.menu = new FacultyMenu(department);
			return;
		}

		System.out.println();
		System.out.println(department.holdExamBoard(student.getStudentID(), summary.getQca(),
				summary.getFailedModules()));

		App.menu = new FacultyMenu(department);
	}
}
