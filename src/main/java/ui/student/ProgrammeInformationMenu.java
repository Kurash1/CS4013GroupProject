package ui.student;
import java.util.ArrayList;
import java.util.Comparator;

import app.App;
import ui.IMenu;
import uni.Programme;
import uni.ProgrammeModule;
import uni.Student;

/**
 * Shows a student the programme they are registered on: its code, title,
 * award, department, duration and the modules it contains, grouped by year
 * and semester.
 *
 * @author Belén López Juárez
 * @see uni.Programme
 * @see StudentMenu
 */
public class ProgrammeInformationMenu implements IMenu {
	/**
	 * The logged-in student.
	 */
	private Student student;

	/**
	 * Creates the menu.
	 *
	 * @param student the logged-in student
	 */
	public ProgrammeInformationMenu (Student student) {
		this.student = student;
	}

	/**
	 * Prints the student's programme information and returns to the student menu.
	 */
	public void Open() {
		System.out.println("===== PROGRAMME INFORMATION =====");

		Programme programme = student.getProgramme();

		if (programme == null) {
			System.out.println("You are not registered on a programme.");
			App.menu = new StudentMenu(student);
			return;
		}

		System.out.println("Programme Code: " + programme.getCode());
		System.out.println("Title: " + programme.getTitle());
		System.out.println("Award: " + programme.getAwardType());
		System.out.println("Department: " + programme.getDepartment().getName());
		System.out.println("Duration: " + programme.getDurationYears()
				+ (programme.getDurationYears() == 1 ? " year" : " years"));

		if (programme.isResearch()) {
			System.out.println("Programme Type: Research"
					+ (programme.isStructured() ? " (structured)" : ""));
		}

		printModules(programme);

		App.menu = new StudentMenu(student);
	}

	/**
	 * Lists the modules of the programme by year of study, then by semester, with
	 * the total number of modules and credits.
	 *
	 * @param programme the programme whose modules are listed
	 */
	private void printModules(Programme programme) {
		ArrayList<ProgrammeModule> entries = new ArrayList<>(programme.getModules().values());

		if (entries.isEmpty()) {
			System.out.println("\nNo modules have been added to this programme yet.");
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
			System.out.println(entry.getTerm() + ": " + entry.getModule());
			totalCredits += entry.getModule().getCredits();
		}

		System.out.println("\nTotal modules: " + entries.size());
		System.out.println("Total credits: " + totalCredits);
	}
}
