package ui.student;

import app.App;
import uni.*;
import view.ResultsSummary;
import ui.*;

/**
 * The main menu of a student. From here the student can see and update their
 * personal details, see their programme and registered modules, select
 * optional modules and view their academic transcript.
 *
 * @author Annie Kambili Mzembe
 * @see Student
 * @see PersonalDetailsMenu
 * @see ProgrammeInformationMenu
 * @see RegisteredModulesMenu
 * @see OptionalModulesMenu
 * @see AcademicTranscriptMenu
 */
public class StudentMenu implements IMenu {
	/** The logged-in student. */
	private final Student student;

	/**
	 * Creates the menu.
	 *
	 * @param student the logged-in student
	 */
	public StudentMenu(Student student) {
		this.student = student;
	}

	/**
	 * Shows the options and goes to the menu that the student chooses. Choosing 0
	 * logs the student out and goes back to the main menu.
	 *
	 * @throws Exception if an action of the menu fails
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

		int choice = Input.getInt("Enter your choice: ", 0, 7);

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
