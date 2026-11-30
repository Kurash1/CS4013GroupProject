package test;

import uni.*;
import user.*;
import ui.student.StudentMenu;


/* INTEGRATION HANDOFF: Member 4 will replace the sample-data startup with authenticated CSV-backed data. */
/**
 * A temporary demonstration entry point for the student menu. It does not read
 * the CSV files: it creates a sample department, programme and student and a
 * demonstration account, checks the login of that account and then opens the
 * student menu for the sample student.
 *
 * <p>
 * The real entry point of the application is {@link app.App}.
 * </p>
 *
 * @author Annie Kambili Mzembe
 * @see StudentMenu
 * @see app.App
 */
public class StudentRecordsSimulation {

	/**
	 * Starts the demonstration student menu. CSV-backed student retrieval remains
	 * pending.
	 * 
	 * @param args command-line arguments (unused)
	 * @throws Exception if authentication or menu startup fails
	 */
	public static void main(String[] args) throws Exception {

		System.out.println("====================================");
		System.out.println("       STUDENT RECORDS SYSTEM       ");
		System.out.println("====================================");

		/*
		 * SAMPLE STUDENT DATA
		 *
		 * This is temporary demonstration data.
		 * In the completed application, student information should
		 * be retrieved from the system's CSV files.
		 */

		// Temporary programme for the standalone demonstration.
		Department department = new Department("Demo Computing");
		Programme programme = Programme.create("UNDERGRADUATE", "DEMO",
				"Demo Computing", department.getName(), 4, false);

		Student student = new Student(
				"John",
				"Murphy",
				"12345678",
				"john.murphy@studentmail.ul.ie",
				"Castletroy, Limerick",
				"Dublin, Ireland",
				"0871234567",
				programme.getCode());

		/*
		 * TRANSCRIPT
		 *
		 * Transcript currently depends on Programme, Progression
		 * and AwardClassification, which are being developed
		 * by other group members.
		 *
		 * We temporarily pass null so that the student menu
		 * can be demonstrated before those classes are integrated.
		 */

		/*
		 * STUDENT MENU
		 *
		 * In the completed application, the logged-in student's
		 * own Student object and transcript should be passed here.
		 *
		 * Login and user authentication should be connected
		 * through Member 4's system-management classes.
		 */

		// Pass Jesse's authenticated login to the student menu (Member 4(Jesse)
		// Login.java)
		// Temporary demonstration account, not CSV-backed authentication.
		IUser demo = new StudentUser("john-murphy", "demo-only", "12345678");
		if (IUser.tryLogin(demo, "demo-only") == false)
			return;
		StudentMenu studentMenu = new StudentMenu(student);

		// Start the student menu.
		studentMenu.Open();

		System.out.println("\nThank you for using the Student Records System.");
		System.out.println("Application closed.");
	}
}

/*
 * // Member 4 must supply the authenticated student and their saved records.
 * private static Student loadAuthenticatedStudent() {
 * throw new UnsupportedOperationException("Not yet implemented");
 * }
 * private static Transcript loadStudentTranscript(Student student) {
 * throw new UnsupportedOperationException("Not yet implemented");
 * }
 */
