package ui.faculty;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Student;
import view.Progression;
import view.ResultsSummary;

/**
 * Lets faculty check whether a student meets the minimum academic standard to
 * progress, for one year of study or for all years together.
 *
 * <p>
 * Assumption: the rule in {@link Progression} is used (QCA of at least 2.00 and
 * no failed module).
 * </p>
 *
 * @author Belén López Juárez
 * @author Jesse Ranta
 * @see ResultsSummary
 * @see Progression
 */
public class ProgressionStatusMenu implements IMenu {
	/** The department of the faculty member. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department of the logged-in faculty member
	 */
	public ProgressionStatusMenu(Department department) {
		this.department = department;
	}

	/**
	 * Asks for a student and a year, prints the progression status and returns to
	 * the faculty menu.
	 */
	public void Open() {
		System.out.println("===== PROGRESSION STATUS =====");

		Student student = Input.getStudent();
		int year = Input.getInt("Year of study (1-8, 0 for all years): ", 0, 8);

		ResultsSummary summary = ResultsSummary.of(student.getStudentID(), year == 0 ? null : year);

		if (!summary.hasResults()) {
			System.out.println("No results found for " + student.getFirstName() + " "
					+ student.getLastName() + (year == 0 ? "." : " in year " + year + "."));
			App.menu = new FacultyMenu(department);
			return;
		}

		Progression progression = summary.getProgression();

		System.out.println("\nStudent: " + student.getFirstName() + " " + student.getLastName() + " ("
				+ student.getStudentID() + ")");
		System.out.println(year == 0 ? "All years" : "Year " + year);
		System.out.println("Modules: " + summary.getModuleCount() + " (" + summary.getCredits() + " credits)");
		System.out.println("QCA: " + String.format("%.2f", summary.getQca()));
		System.out.println("Failed modules: " + summary.getFailedModules());
		System.out.println("Status: " + progression.getStatus());
		System.out.println(progression.getReason());

		App.menu = new FacultyMenu(department);
	}
}
