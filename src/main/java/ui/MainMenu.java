package ui;

import app.App;

/**
 * The first menu of the application. It lets the user log in or exit.
 *
 * @author Jesse Ranta
 * @see LoginMenu
 * @see IMenu
 */
public class MainMenu implements IMenu {
	/**
	 * Shows the options and goes to the login menu, or stops the application.
	 *
	 * @throws Exception if an action of the menu fails
	 */
	public void Open() throws Exception {
		System.out.println("===== MAIN MENU =====");
		System.out.println("1. Login");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 1);
		if (choice == 1) {
			App.menu = new LoginMenu();
		} else if (choice == 0) {
			App.running = false;
		}
	}
}
