package ui;

import app.App;
import uni.Department;
import uni.Module;
import uni.Programme;
import uni.Student;
import user.IUser;

/**
 * Helper methods that read values from the keyboard. They repeat the question
 * until the user types a valid value, so the menus do not have to check it.
 *
 * @author Jesse Ranta
 * @see app.App#input
 */
public class Input {
	/**
	 * Asks for a whole number, with no limits.
	 *
	 * @param request the question shown to the user
	 * @return the number typed by the user
	 */
	public static int getInt(String request) {
		return getInt(request, Integer.MIN_VALUE, Integer.MAX_VALUE);
	}
	
	/**
	 * Asks for a whole number between two limits and repeats the question until
	 * the user types one.
	 *
	 * @param request the question shown to the user
	 * @param min     the smallest accepted number
	 * @param max     the largest accepted number
	 * @return the number typed by the user, from min to max (both included)
	 */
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

	/**
	 * Asks for a line of text.
	 *
	 * @param request the question shown to the user
	 * @return the line typed by the user
	 */
	public static String getString(String request) {
		System.out.print(request);
		return App.input.nextLine();
	}

	/**
	 * Asks for a username until it belongs to an existing account.
	 *
	 * @return the account with that username
	 */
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

	/**
	 * Asks for a student ID until it belongs to an existing student.
	 *
	 * @return the student with that ID
	 */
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

	/**
	 * Asks for a module code until it belongs to an existing module.
	 *
	 * @return the module with that code
	 */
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

	/**
	 * Asks for a department name until it belongs to an existing department.
	 *
	 * @return the department with that name
	 */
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

	/**
	 * Asks for a programme code until it belongs to an existing programme.
	 *
	 * @return the programme with that code
	 */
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
