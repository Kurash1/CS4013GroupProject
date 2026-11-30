package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import ui.MainMenu;

/**
 * The main menu of an administrator. From here the administrator can manage
 * users, departments, programmes and modules.
 *
 * @author Annie Kambili Mzembe
 * @see UsersMenu
 * @see DepartmentsMenu
 * @see ProgrammesMenu
 * @see ModuleMenu
 */
public class AdminMenu implements IMenu {
	/**
	 * Shows the options and goes to the menu that the administrator chooses.
	 */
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
