package ui;

import app.App;
import user.IUser;

public class Input {
	public static int getInt(String request) {
		return getInt(request, Integer.MIN_VALUE, Integer.MAX_VALUE);
	}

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

	public static String getString(String request) {
		System.out.print(request);
		return App.input.nextLine();
	}

	public static IUser getUser() {
		IUser user = null;

		do {
			String username = getString("Enter your Username: ");
			user = IUser.getUser(username);
			if (user == null)
				System.out.println("No user with that username exists");
		} while (user == null);

		return user;
	}
}
