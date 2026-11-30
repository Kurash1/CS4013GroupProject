package ui.faculty;

import java.util.ArrayList;
import app.App;
import uni.*;
import view.*;
import ui.*;
import ui.student.AcademicTranscriptMenu;

/**
 * Command-line menu for faculty staff. Lets them enter module results and look
 * up semester QCA, progression, award classification and exam board decisions.
 * Results are kept in memory for now; but can be replaced by member 1 or 4 :).
 */
public class FacultyMenu implements IMenu {
	private Department department;

	/*
	 * Creates the menu.
	 * Uses as parameter the department that holds the exam boards.
	 */
	public FacultyMenu(Department department) {
		this.department = department;
	}

	// Runs the menu until the user chooses to exit.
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
