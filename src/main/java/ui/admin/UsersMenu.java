package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Student;
import user.AdminUser;
import user.FacultyUser;
import user.IUser;
import user.StudentUser;

/**
 * Menu for administrators to list, view, edit and create user accounts of the
 * three kinds: students, faculty members and administrators.
 *
 * @author Annie Kambili Mzembe
 * @see user.IUser
 * @see AdminMenu
 */
public class UsersMenu implements IMenu {
	/**
	 * Shows the options and carries out the one that the administrator chooses.
	 *
	 * @throws Exception if an action of the menu fails
	 */
	public void Open() throws Exception {
		System.out.println("===== USERS MENU =====");
		System.out.println("1. List Users");
		System.out.println("2. View User");
		System.out.println("3. New User");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 3);

		if (choice == 0) {
			App.menu = new AdminMenu();
		} else if (choice == 1) {
			ListUsers();
		} else if (choice == 2) {
			ViewUser();
		} else if (choice == 3) {
			NewUser();
		}
	}

	/**
	 * Prints the username of every account.
	 */
	private void ListUsers() {
		System.out.println();
		for (IUser user : IUser.users.values()) {
			System.out.println(user.getUsername());
		}
	}

	/**
	 * Shows one account and lets the administrator reset its password or edit its
	 * details: the department of a faculty member, or the personal details and
	 * programme of a student.
	 *
	 * @throws Exception if the password cannot be changed
	 */
	private void ViewUser() throws Exception {
		IUser user = Input.getUser();
		System.out.println();
		System.out.println(user);
		System.out.println("1. Reset Password");
		System.out.println("2. Edit Account Details");
		System.out.println("0. Return");

		int action = Input.getInt("Choice: ", 0, 2);
		if (action == 0)
			return;
		if (action == 1) {
			String password = Input.getString("New Password: ");
			if (!password.isBlank())
				user.setPassword(password);
			else
				System.out.println("Password required");
			return;
		}

		if (user instanceof FacultyUser faculty) {
			faculty.setDepartment(Input.getDepartment().getName());
			return;
		}

		if (!(user instanceof StudentUser studentUser))
			return;

		Student student = studentUser.getStudent();
		if (student == null) {
			System.out.println("No linked student record exists.");
			return;
		}

		System.out.println("1. First Name: " + student.getFirstName());
		System.out.println("2. Last Name: " + student.getLastName());
		System.out.println("3. Email: " + student.getEmail());
		System.out.println("4. Phone Number: " + student.getPhoneNumber());
		System.out.println("5. Term-Time Address: " + student.getTermTimeAddress());
		System.out.println("6. Correspondence Address: " + student.getCorrespondenceAddress());
		System.out.println("7. Programme: " + student.getProgrammeCode());
		System.out.println("0. Return to Users Menu");

		int choice = Input.getInt("Would you like to Update any Field? ", 0, 7);
		if (choice == 1)
			student.setFirstName(Input.getString("New First Name: "));
		else if (choice == 2)
			student.setLastName(Input.getString("New Last Name: "));
		else if (choice == 3)
			student.setEmail(Input.getString("New Email: "));
		else if (choice == 4)
			student.setPhoneNumber(Input.getString("New Phone Number: "));
		else if (choice == 5)
			student.setTermTimeAddress(Input.getString("New Term-Time Address: "));
		else if (choice == 6)
			student.setCorrespondenceAddress(Input.getString("New Correspondence Address: "));
		else if (choice == 7)
			student.setProgramme(Input.getProgramme().getCode());
	}

	/**
	 * Asks which kind of account to create and goes to the matching method.
	 *
	 * @throws Exception if the account cannot be created
	 */
	private void NewUser() throws Exception {
		System.out.println("1. Student");
		System.out.println("2. Faculty");
		System.out.println("3. Admin");
		System.out.println("0. Exit");
		int choice = Input.getInt("Choice: ", 0, 3);

		if (choice == 0)
			return;
		else if (choice == 1)
			NewStudentUser();
		else if (choice == 2)
			NewFacultyUser();
		else if (choice == 3)
			NewAdminUser();
	}

	/**
	 * Creates a student record and the account that gives access to it. The
	 * username of the account is the student ID. A programme must exist first.
	 *
	 * @throws Exception if the account cannot be created
	 */
	private void NewStudentUser() throws Exception {
		String studentID = Input.getString("StudentID: ");
		while (IUser.users.containsKey(studentID))
			studentID = Input.getString("A user with that username already exists, try again.\nUsername: ");
		String firstName = Input.getString("First Name: ");
		String lastName = Input.getString("Last Name: ");
		String email = Input.getString("Email: ");
		String termTimeAddress = Input.getString("Term Time Address: ");
		String correspondenceAddress = Input.getString("Correspondence Address: ");
		String phoneNumber = Input.getString("Phone Number: ");

		String password = Input.getString("Password: ");

		if (uni.Programme.programmes.isEmpty()) {
			System.out.println("Create a programme first.");
			return;
		}
		uni.Programme programme = Input.getProgramme();
		new Student(firstName, lastName, studentID, email, termTimeAddress, correspondenceAddress, phoneNumber,
				programme.getCode());
		new StudentUser(studentID, password, studentID);
	}

	/**
	 * Creates a faculty account in an existing department.
	 *
	 * @throws Exception if the account cannot be created
	 */
	private void NewFacultyUser() throws Exception {
		String username = Input.getString("Username: ");
		while (IUser.users.containsKey(username))
			username = Input.getString("A user with that username already exists, try again.\nUsername: ");

		Department department = Input.getDepartment();
		String password = Input.getString("Password: ");

		new FacultyUser(username, password, department.getName());
	}

	/**
	 * Creates an administrator account.
	 *
	 * @throws Exception if the account cannot be created
	 */
	private void NewAdminUser() throws Exception {
		String username = Input.getString("Username: ");
		while (IUser.users.containsKey(username))
			username = Input.getString("A user with that username already exists, try again.\nUsername: ");

		String password = Input.getString("Password: ");

		new AdminUser(username, password);
	}
}
