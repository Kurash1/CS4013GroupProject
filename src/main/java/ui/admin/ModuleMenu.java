package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Module;
import user.FacultyUser;
import user.IUser;

public class ModuleMenu implements IMenu {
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

	public void ListModules() {
		System.out.println();
		for (Module module : Module.modules.values()) {
			System.out.println(module.getCode());
		}
	}

	public void ViewModule() {
		Module module = Input.getModule();
		System.out.println();
		System.out.println(module);
	}

	public void NewModule() {
		String code = Input.getString("Module Code: ");
		while (Module.modules.containsKey(code))
			code = Input.getString("Module with this id already exists\nModule Code: ");
		String title = Input.getString("Title: ");
		int credits = Input.getInt("Credits: ", 0, Integer.MAX_VALUE);
		System.out.println("1. Is Pass Fail");
		System.out.println("2. Is Not Pass Fail");
		int passFail = Input.getInt("Choice: ", 1, 2);
		String lecturer = Input.getString("Lecturer: ");
		while (IUser.users.containsKey(lecturer) == false
				|| !(IUser.users.get(lecturer) instanceof FacultyUser))
			lecturer = Input.getString("No faculty by that username\nLecturer: ");

		Module module = new Module(code, title, credits, passFail == 1);
		module.setLecturer(lecturer);
	}
}
