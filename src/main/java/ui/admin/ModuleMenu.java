package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Module;
import user.FacultyUser;
import user.IUser;

/**
 * Menu for administrators to list, view, edit and create modules. A module
 * has a lecturer, who must be a faculty user.
 *
 * @author TODO (add the author found with git log)
 * @see uni.Module
 * @see AdminMenu
 */
public class ModuleMenu implements IMenu {
	/**
	 * Shows the options and carries out the one that the administrator chooses.
	 */
	public void Open() {
		System.out.println("===== MODULE MENU =====");
		System.out.println("1. List Modules");
		System.out.println("2. View Module");
		System.out.println("3. New Module");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 3);

		if (choice == 0) {
			App.menu = new AdminMenu();
		} else if (choice == 1) {
			ListModules();
		} else if (choice == 2) {
			ViewModule();
		} else if (choice == 3) {
			NewModule();
		}
	}

	/**
	 * Prints the code of every module.
	 */
	public void ListModules() {
		System.out.println();
		for (Module module : Module.modules.values()) {
			System.out.println(module.getCode());
		}
	}

	/**
	 * Shows one module and lets the administrator change its lecturer, title,
	 * credits or Pass/Fail setting, or remove the lecturer.
	 */
	public void ViewModule() {
		Module module = Input.getModule();
		System.out.println();
		System.out.println(module);
		System.out.println("1. Lecturer: " + module.getLecturer());
		System.out.println("2. Remove Lecturer");
		System.out.println("3. Title: " + module.getTitle());
		System.out.println("4. Credits: " + module.getCredits());
		System.out.println("5. Pass/Fail: " + module.isPassFail());
		System.out.println("0. Return to Module Menu");
		int choice = Input.getInt("Would you like to Update any Field? ", 0, 5);
		if (choice == 1) {
			String lecturer = Input.getString("New Lecturer Username: ");
			while ((IUser.getUser(lecturer) instanceof FacultyUser) == false)
				lecturer = Input.getString("No faculty by that username. Try again: ");
			module.setLecturer(lecturer);
		} else if (choice == 2) {
			module.setLecturer(null);
		} else if (choice == 3) {
			try {
				module.setTitle(Input.getString("New Title: "));
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} else if (choice == 4)
			module.setCredits(Input.getInt("Credits: ", 1, 60));
		else if (choice == 5)
			module.setPassFail(Input.getInt("1. Pass/Fail, 2. Graded: ", 1, 2) == 1);
	}

	/**
	 * Creates a module. It asks for a code that is not in use, the title, the
	 * credits, whether it is Pass/Fail or graded, and the lecturer, who must be
	 * an existing faculty user.
	 */
	public void NewModule() {
		String code = Input.getString("Module Code: ");
		while (Module.modules.containsKey(code))
			code = Input.getString("Module with this id already exists\nModule Code: ");
		String title = Input.getString("Title: ");
		int credits = Input.getInt("Credits: ", 0, Integer.MAX_VALUE);
		System.out.println("1. Pass/Fail");
		System.out.println("2. Graded");
		int passFail = Input.getInt("Choice: ", 1, 2);
		String lecturer = Input.getString("Lecturer: ");
		while (IUser.users.containsKey(lecturer) == false
				|| !(IUser.users.get(lecturer) instanceof FacultyUser))
			lecturer = Input.getString("No faculty by that username\nLecturer: ");

		Module module = new Module(code, title, credits, passFail == 1);
		module.setLecturer(lecturer);
	}
}
