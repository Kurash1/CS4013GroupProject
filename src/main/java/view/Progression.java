package view;

/**
 * Decides whether a student meets the minimum standard to progress.
 * Rule used: QCA of at least 2.00 AND no failed modules (no grade below D2).
 *
 * @author Belén López Juárez
 * @see Grades
 * @see ResultsSummary
 */
public class Progression {
	/** The lowest QCA that allows a student to progress. */
	public static final double MINIMUM_QCA = 2.0;

	/** The QCA of the student. */
	private double qca;
	/** The number of modules the student failed. */
	private int failedModules;

	/**
	 * Creates a progression check.
	 *
	 * @param qca           the student's QCA
	 * @param failedModules the number of modules the student failed
	 */
	public Progression(double qca, int failedModules) {
		this.qca = qca;
		this.failedModules = failedModules;
	}

	/**
	 * Tells if the student can progress.
	 *
	 * @return true if the QCA is at least {@link #MINIMUM_QCA} and there are no
	 *         failed modules
	 */
	public boolean canProgress() {
		return qca >= MINIMUM_QCA && failedModules == 0;
	}

	/**
	 * Returns the progression status as text.
	 *
	 * @return "PROGRESS" or "DOES NOT MEET STANDARD"
	 */
	public String getStatus() {
		if (canProgress()) {
			return "PROGRESS";
		}
		return "DOES NOT MEET STANDARD";
	}

	/**
	 * Returns a short explanation of the status.
	 *
	 * @return why the student can progress, or which of the conditions (QCA below
	 *         the minimum, failed modules) are not met
	 */
	public String getReason() {
		if (canProgress()) {
			return "QCA is at least 2.00 and there are no failed modules.";
		}
		String reason = "";
		if (qca < MINIMUM_QCA) {
			reason += "QCA is below 2.00. ";
		}
		if (failedModules > 0) {
			reason += failedModules + " failed module(s).";
		}
		return reason.trim();
	}

	/**
	 * Returns the QCA used.
	 *
	 * @return the student's QCA
	 */
	public double getQca() {
		return qca;
	}

	/**
	 * Returns the number of failed modules.
	 *
	 * @return the number of modules the student failed
	 */
	public int getFailedModules() {
		return failedModules;
	}

	/**
	 * Returns the progression decision as readable text.
	 *
	 * @return the status followed by the reason in brackets, for example
	 *         "DOES NOT MEET STANDARD (QCA is below 2.00.)"
	 */
	@Override
	public String toString() {
		return getStatus() + " (" + getReason() + ")";
	}
}
