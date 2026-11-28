package ui.student;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Student;

public class PersonalDetailsMenu implements IMenu {
	private Student student;

	public PersonalDetailsMenu(Student student) {
		this.student = student;
	}

	/**
	 * Displays personal details and allows for updating them.
	 * 
	 * @throws Exception called operation fails
	 */
	public void Open() throws Exception {
		System.out.println("===== PERSONAL DETAILS =====");

		System.out.println("Student ID: " + student.getStudentID());
		System.out.println("1. First Name: " + student.getFirstName());
		System.out.println("2. Last Name: " + student.getLastName());
		System.out.println("3. Email: " + student.getEmail());
		System.out.println("4. Phone Number: " + student.getPhoneNumber());
		System.out.println("5. Term-Time Address: "
				+ student.getTermTimeAddress());
		System.out.println("6. Correspondence Address: "
				+ student.getCorrespondenceAddress());
		System.out.println("0. To return to Student Menu");

		int choice = Input.getInt("Would you like to Update any Field? ", 0, 6);

		if (choice == 0) {
			App.menu = new StudentMenu(student);
		} else if (choice == 1) {
			student.setFirstName(Input.getString("New First Name: "));
		} else if (choice == 2) {
			student.setLastName(Input.getString("New Last Name: "));
		} else if (choice == 3) {
			student.setEmail(Input.getString("New Email: "));
		} else if (choice == 4) {
			student.setPhoneNumber(Input.getString("New Phone Number: "));
		} else if (choice == 5) {
			student.setTermTimeAddress(Input.getString("New Term-Time Address: "));
		} else if (choice == 6) {
			student.setCorrespondenceAddress(Input.getString("new CorrespondenceAddress: "));
		}
	}
}
