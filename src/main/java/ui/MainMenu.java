package ui;

import app.App;

public class MainMenu implements IMenu {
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
