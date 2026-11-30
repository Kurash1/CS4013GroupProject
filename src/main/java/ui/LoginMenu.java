package ui;

import user.*;
import app.*;

/**
 * Asks for a username and a password and, when they are correct, opens the
 * menu of that kind of user (administrator, faculty member or student).
 *
 * @author Jesse Ranta
 * @see user.IUser
 * @see IMenu
 */
public class LoginMenu implements IMenu {
	/**
	 * Asks for the username, repeats the request for the password until it is
	 * correct, and then sets the menu of the user as the current menu.
	 *
	 * @throws Exception if the password cannot be checked
	 */
	public void Open() throws Exception {
		System.out.println("===== LOGIN MENU =====");
		IUser user = Input.getUser();

		while (IUser.tryLogin(user, Input.getString("Enter your Password: ")) == false) {
			System.out.println("Invalid Password");
		}

		App.menu = user.getMenu();
	}
}
