package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import ui.MainMenu;

public class AdminMenu implements IMenu {
	public void Open() {
		System.out.println("===== ADMIN MENU =====");
		System.out.println("1. Users");
		System.out.println("2. Departments");
		System.out.println("3. Programmes");
		System.out.println("4. Modules");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 4);

		if (choice == 0) {
			App.menu = new MainMenu();
		} else if (choice == 1) {
			App.menu = new UsersMenu();
		} else if (choice == 2) {
			App.menu = new DepartmentsMenu();
		} else if (choice == 3) {
			App.menu = new ProgrammesMenu();
		} else if (choice == 4) {
			App.menu = new ModuleMenu();
		}
	}
}
