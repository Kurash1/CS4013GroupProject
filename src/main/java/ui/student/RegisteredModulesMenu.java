package ui.student;
import java.util.ArrayList;
import java.util.Comparator;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Module;
import uni.Programme;
import uni.ProgrammeModule;
import uni.Student;

/**
 * Shows the modules a student is registered on. A student is registered on the
 * modules of their programme, so the list comes from the programme's module
 * entries (year of study and semester). The list contains all compulsory
 * modules of the programme plus the optional modules the student selected in
 * {@link OptionalModulesMenu}.
 *
 * @author Jesse Ranta and Belén López Juárez
 * @see uni.ProgrammeModule
 * @see StudentMenu
 */
public class RegisteredModulesMenu implements IMenu {
	/**
	 * The logged-in student.
	 */
	private Student student;

	/**
	 * Creates the menu.
	 *
	 * @param student the logged-in student
	 */
	public RegisteredModulesMenu(Student student) {
		this.student = student;
	}

	/**
	 * Asks for a year of study, prints the registered modules for it and returns
	 * to the student menu.
	 */
	public void Open() {
		System.out.println("===== REGISTERED MODULES =====");

		Programme programme = student.getProgramme();

		if (programme == null) {
			System.out.println("You are not registered on a programme.");
			App.menu = new StudentMenu(student);
			return;
		}

		System.out.println("Programme: " + programme.getCode() + " " + programme.getTitle());
		int year = Input.getInt("Year of study (1-" + programme.getDurationYears() + ", 0 for all years): ", 0, programme.getDurationYears());

		ArrayList<ProgrammeModule> entries = new ArrayList<>();
		for (ProgrammeModule entry : programme.getModules().values()) {
			boolean registered = !entry.isOptional()
					|| student.hasSelectedOptional(entry.getModule().getCode());
			if (registered && (year == 0 || entry.getYearOfStudy() == year)) {
				entries.add(entry);
			}
		}

		if (entries.isEmpty()) {
			System.out.println("\nNo registered modules found" + (year == 0 ? "." : " for year " + year + "."));
			App.menu = new StudentMenu(student);
			return;
		}

		entries.sort(Comparator.comparingInt(ProgrammeModule::getYearOfStudy)
				.thenComparing(ProgrammeModule::getTerm)
				.thenComparing(e -> e.getModule().getCode()));

		int totalCredits = 0;
		int currentYear = -1;
		for (ProgrammeModule entry : entries) {
			if (entry.getYearOfStudy() != currentYear) {
				currentYear = entry.getYearOfStudy();
				System.out.println("\n--- Year " + currentYear + " ---");
			}
			Module module = entry.getModule();
			System.out.println(entry.getTerm() + ": " + module + (entry.isOptional() ? " [Optional]" : "") + (module.isPassFail() ? " [Pass/Fail]" : ""));
			totalCredits += module.getCredits();
		}

		System.out.println("\nTotal modules: " + entries.size());
		System.out.println("Total credits: " + totalCredits);

		App.menu = new StudentMenu(student);
	}
}
