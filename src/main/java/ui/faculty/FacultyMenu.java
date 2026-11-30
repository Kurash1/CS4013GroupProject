package ui.faculty;

import app.App;
import uni.*;
import view.*;
import ui.*;
import ui.student.AcademicTranscriptMenu;

/**
 * The main menu of a faculty member. From here they can record module results,
 * look up the semester QCA, the progression status and the award classification
 * of a student, hold an exam board, view a student's transcript and see a
 * student's overall QCA. All the options work on the department the faculty
 * member belongs to.
 *
 * @author Belén López Juárez
 * @author Jesse Ranta
 * @see RecordResultMenu
 * @see SemesterQCAMenu
 * @see ProgressionStatusMenu
 * @see AwardClassificationMenu
 * @see HoldExamBoardMenu
 * @see AcademicTranscriptMenu
 * @see ResultsSummary
 */
public class FacultyMenu implements IMenu {
	/** The department of the faculty member, which holds the exam boards. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department that holds the exam boards
	 */
	public FacultyMenu(Department department) {
		this.department = department;
	}

	/**
	 * Shows the options and carries out the one that the faculty member chooses:
	 * it goes to the menu for that option, shows the transcript of a student (6),
	 * or prints the overall QCA of a student (7), and in that last case the menu
	 * is shown again. Choosing 0 goes back to the main menu.
	 */
	public void Open() {
		System.out.println("===== Faculty Menu =====");
		System.out.println("1. Record module result");
		System.out.println("2. Show semester QCA");
		System.out.println("3. Show progression status");
		System.out.println("4. Show award classification");
		System.out.println("5. Hold exam board");
		System.out.println("6. View Student Transcript");
		System.out.println("7. Student Overall QCA");
		System.out.println("0. Exit");
		int choice = Input.getInt("Choice: ", 0, 8);

		if (choice == 1) {
			App.menu = new RecordResultMenu(department);
		} else if (choice == 2) {
			App.menu = new SemesterQCAMenu(department);
		} else if (choice == 3) {
			App.menu = new ProgressionStatusMenu(department);
		} else if (choice == 4) {
			App.menu = new AwardClassificationMenu(department);
		} else if (choice == 5) {
			App.menu = new HoldExamBoardMenu(department);
		} else if (choice == 6) {
			Student student = Input.getStudent();
			App.menu = new AcademicTranscriptMenu(student, this);
		} else if (choice == 7) {
			Student student = Input.getStudent();
			ResultsSummary summary = ResultsSummary.of(student.getStudentID(), null);
			System.out.println(String.format("Student Overall QCA: %.02f", summary.getQca()));
		} else if (choice == 0) {
			App.menu = new MainMenu();
		} else {
			System.out.println("Invalid choice.");
		}
	}

	/*
	 * private void holdExamBoard() {
	 * String id = Input.getString("Student ID: ");
	 * ArrayList<Double> marks = new ArrayList<>();
	 * ArrayList<Integer> credits = new ArrayList<>();
	 * collect(id, 0, marks, credits);
	 * if (marks.isEmpty()) {
	 * System.out.println("No results found.");
	 * return;
	 * }
	 * double qca = Grades.calculateQCA(marks, credits);
	 * System.out.println(department.holdExamBoard(id, qca,
	 * Grades.countFails(marks)));
	 * }
	 */
}
