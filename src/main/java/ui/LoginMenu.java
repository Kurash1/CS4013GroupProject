package ui;

import user.*;
import app.*;

public class LoginMenu implements IMenu {
	public void Open() throws Exception {
		System.out.println("===== LOGIN MENU =====");

		int choice = Input.getInt("Would you like to Login (1) or Exit (0): ", 0, 1);
		if (choice == 0) {
			App.running = false;
			return;
		}

		IUser user = Input.getUser();

		while (IUser.tryLogin(user, Input.getString("Enter your Password: ")) == false) {
			System.out.println("Invalid Password");
		}

		App.menu = user.getMenu();
	}
}
