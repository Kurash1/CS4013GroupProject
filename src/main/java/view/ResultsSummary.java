package view;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import uni.Module;
import uni.Semester;

/**
 * Summarises the results a student has recorded: the cumulative QCA, the
 * number of modules, the credits and the number of failed modules. It can cover
 * one year of study or all years.
 *
 * <p>
 * It is used by the faculty menus (progression, award classification and exam
 * board), so the QCA is calculated in one place. It uses {@link Grades} for the
 * calculation, so it follows the same rules as
 * {@link Semester#calculateSemesterQCA()}.
 * </p>
 *
 * @author Belén López Juárez
 * @see Grades
 * @see Progression
 */
public class ResultsSummary {
	private int moduleCount;
	private int credits;
	private double qca;
	private int failedModules;

	private ResultsSummary() {
	}

	/**
	 * Collects the recorded results of a student.
	 *
	 * @param studentID the student's ID
	 * @param year      year of study, or null for all years
	 * @return the summary; check {@link #hasResults()} before using it
	 */
	public static ResultsSummary of(String studentID, Integer year) {
		ArrayList<Double> marks = new ArrayList<>();
		ArrayList<Integer> moduleCredits = new ArrayList<>();

		for (Semester semester : Semester.getSemesters(studentID, Optional.empty(), year)) {
			for (Map.Entry<String, Double> result : semester.getModuleResults().entrySet()) {
				Module module = Module.getModule(result.getKey());
				if (module == null) {
					continue; // the module no longer exists, so it has no credits
				}
				marks.add(result.getValue());
				moduleCredits.add(module.getCredits());
			}
		}

		ResultsSummary summary = new ResultsSummary();
		summary.moduleCount = marks.size();
		for (int c : moduleCredits) {
			summary.credits += c;
		}
		summary.qca = Grades.calculateQCA(marks, moduleCredits);
		summary.failedModules = Grades.countFails(marks);
		return summary;
	}

	/**
	 * Says whether any result was found.
	 *
	 * @return true if at least one result was found
	 */
	public boolean hasResults() {
		return moduleCount > 0;
	}

	/**
	 * Returns the number of modules with a result.
	 *
	 * @return number of modules with a result
	 */
	public int getModuleCount() {
		return moduleCount;
	}

	/**
	 * Returns the total credits of the modules with a result.
	 *
	 * @return total credits of those modules
	 */
	public int getCredits() {
		return credits;
	}

	/**
	 * Returns the cumulative QCA of the results.
	 *
	 * @return the credit-weighted QCA, or 0 if there are no results
	 */
	public double getQca() {
		return qca;
	}

	/**
	 * Returns the number of failed modules.
	 *
	 * @return number of modules with a failing grade (below 30%)
	 */
	public int getFailedModules() {
		return failedModules;
	}

	/**
	 * Returns the progression decision for these results.
	 *
	 * @return the progression decision, based on the QCA and the failed modules
	 */
	public Progression getProgression() {
		return new Progression(qca, failedModules);
	}
}
