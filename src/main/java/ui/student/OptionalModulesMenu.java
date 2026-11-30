package ui.student;
import java.util.ArrayList;
import java.util.Comparator;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Programme;
import uni.ProgrammeModule;
import uni.Student;

/**
 * Lets a student choose which optional modules of their programme they want to
 * take. Compulsory modules are not shown here, because the student is always
 * registered on them (see {@link RegisteredModulesMenu}).
 *
 * <p>
 * Assumptions: there is no limit on the number of optional modules or credits a
 * student can choose, and a selection can be changed at any time.
 * </p>
 *
 * @author Belén López juárez and Jesse Ranta
 * @see uni.ProgrammeModule#isOptional()
 * @see uni.Student#selectOptional(String)
 * @see StudentMenu
 */
public class OptionalModulesMenu implements IMenu {
	/**
	 * The logged-in student.
	 */
	private Student student;

	/**
	 * Creates the menu.
	 *
	 * @param student the logged-in student
	 */
	public OptionalModulesMenu(Student student) {
		this.student = student;
	}

	/**
	 * Lists the optional modules, lets the student select or deselect one and
	 * returns to the student menu when they choose 0.
	 */
	public void Open() {
		System.out.println("===== OPTIONAL MODULE SELECTION =====");

		Programme programme = student.getProgramme();

		if (programme == null) {
			System.out.println("You are not registered on a programme.");
			App.menu = new StudentMenu(student);
			return;
		}

		ArrayList<ProgrammeModule> optional = new ArrayList<>();
		for (ProgrammeModule entry : programme.getModules().values()) {
			if (entry.isOptional()) {
				optional.add(entry);
			}
		}

		if (optional.isEmpty()) {
			System.out.println("Your programme has no optional modules.");
			App.menu = new StudentMenu(student);
			return;
		}

		optional.sort(Comparator.comparingInt(ProgrammeModule::getYearOfStudy)
				.thenComparing(ProgrammeModule::getTerm)
				.thenComparing(e -> e.getModule().getCode()));

		for (int i = 0; i < optional.size(); i++) {
			ProgrammeModule entry = optional.get(i);
			String mark = student.hasSelectedOptional(entry.getModule().getCode())
					? "[SELECTED] "
					: "[ ] ";
			System.out.println((i + 1) + ". " + mark + "Year " + entry.getYearOfStudy() + " "
					+ entry.getTerm() + ": " + entry.getModule());
		}
		System.out.println("0. Back to Student Menu");

		int choice = Input.getInt("Choose a module to select or deselect: ", 0, optional.size());

		if (choice == 0) {
			App.menu = new StudentMenu(student);
			return;
		}

		String code = optional.get(choice - 1).getModule().getCode();
		if (student.hasSelectedOptional(code)) {
			student.deselectOptional(code);
			System.out.println(code + " removed from your selection.");
		} else {
			student.selectOptional(code);
			System.out.println(code + " added to your selection.");
		}
		// The menu stays open (App.menu is unchanged), so the list is shown again.
	}
}
