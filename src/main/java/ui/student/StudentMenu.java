package ui.student;

import app.App;
import uni.*;
import view.ResultsSummary;
import ui.*;

/**
 * Provides a command-line student menu using permissions obtained from Login.
 * Registration and persistence integration remain pending.
 * 
 * @see Student
 */

public class StudentMenu implements IMenu {

	private final Student student;

	/**
	 * Creates the menu and copies the permissions from the supplied login.
	 * 
	 * @param student    associated student
	 * @param transcript student transcript, which may be null
	 */
	public StudentMenu(Student student) {
		this.student = student;
	}

	/**
	 * Displays menu options until logout and reports action failures.
	 */
	public void Open() throws Exception {
		System.out.println("===== STUDENT MENU =====");
		System.out.println("1. View Personal Details");
		System.out.println("2. View Programme Information");
		System.out.println("3. View Registered Modules");
		System.out.println("4. Select Optional Modules");
		System.out.println("5. View Academic Transcript");
		System.out.println("6. Overall QCA");
		System.out.println("7. Progression Status");
		System.out.println("0. Log Out");

		int choice = Input.getInt("Enter your choice: ", 0, 6);

		switch (choice) {
			case 0:
				App.menu = new MainMenu();
				break;
			case 1:
				App.menu = new PersonalDetailsMenu(student);
				break;
			case 2:
				App.menu = new ProgrammeInformationMenu(student);
				break;
			case 3:
				App.menu = new RegisteredModulesMenu(student);
				break;
			case 4:
				App.menu = new OptionalModulesMenu(student);
				break;
			case 5:
				App.menu = new AcademicTranscriptMenu(student, this);
				break;
			case 6: {
				ResultsSummary summary = ResultsSummary.of(student.getStudentID(), null);
				System.out.println(String.format("Overall QCA: %.02f", summary.getQca()));
				break;
			}
			case 7: {
				ResultsSummary summary = ResultsSummary.of(student.getStudentID(), null);
				System.out.println(summary.getProgression().toString());
				break;
			}
			default:
				System.out.println("Invalid choice. Please try again.");
		}
	}
}
