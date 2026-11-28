package ui;

import user.*;
import app.*;

public class LoginMenu implements IMenu {
	public void Open() throws Exception {
		System.out.println("===== LOGIN MENU =====");
		IUser user = Input.getUser();

		while (IUser.tryLogin(user, Input.getString("Enter your Password: ")) == false) {
			System.out.println("Invalid Password");
		}

		App.menu = user.getMenu();
	}
}
