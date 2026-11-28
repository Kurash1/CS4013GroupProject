package app;

import ui.*;
import uni.Department;
import user.FacultyUser;

import java.util.Scanner;
import db.*;

public class App {
	public static IMenu menu = new LoginMenu();
	public static boolean running = true;
	public static Scanner input;

	public static void main(String[] args) throws Exception {
		input = new Scanner(System.in);
		CSVDatabase.deserialize();

		new Department("Science and Engineering");
		new FacultyUser("Science and Engineering", "f1", "password");

		while (running) {
			menu.Open();
		}

		CSVDatabase.serialize();
	}
}
