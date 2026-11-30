package app;

import ui.*;
import java.util.Scanner;
import db.*;

/**
 * This is the main application class for our program. It owns the input stream,
 * the current menu frame, and whether the program should continue to run.
 *
 * @author Jesse Ranta
 */
public class App {
	/**
	 * The current menu frame.
	 */
	public static IMenu menu = new MainMenu();
	/**
	 * Whether the program should continue to run when the program reaches the end
	 * of the previous menu.
	 */
	public static boolean running = true;
	/**
	 * The user input Scanner.
	 */
	public static Scanner input;

	/**
	 * The entrypoint for our program. It deserializes the databases. Then enters
	 * into a loop of showing the next menu object until the program is set to stop.
	 * At which point it serializes all the data back into the CSV files.
	 */
	public static void main(String[] args) throws Exception {
		input = new Scanner(System.in);
		CSVDatabase.deserialize();

		while (running) {
			menu.Open();
			System.out.println();
		}

		CSVDatabase.serialize();
	}
}
