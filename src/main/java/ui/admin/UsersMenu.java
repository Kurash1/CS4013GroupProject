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

public class UsersMenu implements IMenu {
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

	private void ListUsers() {
		System.out.println();
		for (IUser user : IUser.users.values()) {
			System.out.println(user.getUsername());
		}
	}

	private void ViewUser() {
		IUser user = Input.getUser();
		System.out.println();
		System.out.println(user);
	}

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

	private void NewStudentUser() throws Exception {
		String username = Input.getString("Username: ");
		while (IUser.users.containsKey(username))
			username = Input.getString("A user with that username already exists, try again.\nUsername: ");

		Student student = Input.getStudent();
		String password = Input.getString("Password: ");

		new StudentUser(username, password, student.getStudentID());
	}

	private void NewFacultyUser() throws Exception {
		String username = Input.getString("Username: ");
		while (IUser.users.containsKey(username))
			username = Input.getString("A user with that username already exists, try again.\nUsername: ");

		Department department = Input.getDepartment();
		String password = Input.getString("Password: ");

		new FacultyUser(username, password, department.getName());
	}

	private void NewAdminUser() throws Exception {
		String username = Input.getString("Username: ");
		while (IUser.users.containsKey(username))
			username = Input.getString("A user with that username already exists, try again.\nUsername: ");

		String password = Input.getString("Password: ");

		new AdminUser(username, password);
	}
}
