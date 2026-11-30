package ui.faculty;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Programme;
import uni.Student;
import view.AwardClassification;
import view.ResultsSummary;

/**
 * Lets faculty see the award a student would receive, based on the cumulative
 * QCA of all the results recorded so far. The classification rules depend on
 * the type of programme (bachelor's, taught master's, professional doctorate
 * or research), so the decision is made by {@link Programme#classifyAward(double)}.
 *
 * <p>
 * Assumptions: the result is only indicative until every year of the programme
 * has results, and a student with failed modules is shown a warning because the
 * award cannot be conferred until those modules are passed. Discretion bands
 * are only shown for programmes classified by honours grade.
 * </p>
 *
 * @author Belén López Juárez
 * @see ResultsSummary
 * @see Programme
 * @see AwardClassification
 */
public class AwardClassificationMenu implements IMenu {
	/** The department of the faculty member. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department of the logged-in faculty member
	 */
	public AwardClassificationMenu(Department department) {
		this.department = department;
	}

	/**
	 * Asks for a student, prints their award classification and returns to the
	 * faculty menu.
	 */
	public void Open() {
		System.out.println("===== AWARD CLASSIFICATION =====");

		Student student = Input.getStudent();
		Programme programme = student.getProgramme();

		if (programme == null) {
			System.out.println(student.getFirstName() + " " + student.getLastName() + " is not registered on a programme.");
			App.menu = new FacultyMenu(department);
			return;
		}

		ResultsSummary summary = ResultsSummary.of(student.getStudentID(), null);

		if (!summary.hasResults()) {
			System.out.println("No results found for " + student.getFirstName() + " " + student.getLastName() + ".");
			App.menu = new FacultyMenu(department);
			return;
		}

		double qca = summary.getQca();

		System.out.println("\nStudent: " + student.getFirstName() + " " + student.getLastName() + " (" + student.getStudentID() + ")");
		System.out.println("Programme: " + programme);
		System.out.println("Modules: " + summary.getModuleCount() + " (" + summary.getCredits() + " credits)");
		System.out.println("Cumulative QCA: " + String.format("%.2f", qca));
		System.out.println("Award classification: " + programme.classifyAward(qca));

		// Discretion bands only exist for honours classifications.
		boolean honours = programme.getType().equals("UNDERGRADUATE")
				|| programme.getType().equals("TAUGHT_MASTERS");
		if (honours && new AwardClassification(qca).isInDiscretionBand()) {
			System.out.println("Note: the QCA is within the discretionary band, so the exam board " + "may consider the higher award.");
		}

		if (summary.getFailedModules() > 0) {
			System.out.println("Warning: " + summary.getFailedModules() + " failed module(s). The award cannot be conferred until they are passed.");
		}
		System.out.println("(Based on the results recorded so far.)");

		App.menu = new FacultyMenu(department);
	}
}
