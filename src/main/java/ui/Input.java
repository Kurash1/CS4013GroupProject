package ui;

import app.App;
import uni.Department;
import uni.Module;
import uni.Programme;
import uni.Student;
import user.IUser;

public class Input {
	public static int getInt(String request) {
		return getInt(request, Integer.MIN_VALUE, Integer.MAX_VALUE);
	}

	public static int getInt(String request, int min, int max) {
		Integer cur = null;

		while (cur == null) {
			String input = getString(request);

			try {
				cur = Integer.parseInt(input);
				if (cur < min)
					cur = null;
				else if (cur > max)
					cur = null;
				else
					break;
			} catch (Exception e) {
			}

			System.out.println("Invalid input");
		}

		return cur.intValue();
	}

	public static String getString(String request) {
		System.out.print(request);
		return App.input.nextLine();
	}

	public static IUser getUser() {
		IUser user = null;

		do {
			String username = getString("Username: ");
			user = IUser.getUser(username);
			if (user == null)
				System.out.println("No user with that username exists");
		} while (user == null);

		return user;
	}

	public static Student getStudent() {
		Student student = null;

		do {
			String studentID = getString("Student ID: ");
			student = Student.getStudent(studentID);
			if (student == null)
				System.out.println("No student with that id exists");
		} while (student == null);

		return student;
	}

	public static Module getModule() {
		Module module = null;

		do {
			String moduleCode = getString("Module Code: ");
			module = Module.getModule(moduleCode);
			if (module == null)
				System.out.println("No module with that code exists");
		} while (module == null);

		return module;
	}

	public static Department getDepartment() {
		Department department = null;

		do {
			String departmentName = getString("Department Full Name: ");
			department = Department.getDepartment(departmentName);
			if (department == null)
				System.out.println("No department with that name exists");
		} while (department == null);

		return department;
	}

	public static Programme getProgramme() {
		Programme programme = null;

		do {
			String departmentName = getString("Programme code: ");
			programme = Programme.getProgramme(departmentName);
			if (programme == null)
				System.out.println("No programme with that code exists");
		} while (programme == null);

		return programme;
	}
}
