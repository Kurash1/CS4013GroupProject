package view;

/**
 * Works out the final award classification from the final cumulative QCA.
 * Bands: First 3.30, 2.1 at 2.90, 2.2 at 2.50, Third 2.00, otherwise no
 * honours.
 *
 * <p>
 * This class only applies the honours bands. To classify the award of a
 * student according to the type of their programme (bachelor's, master's,
 * doctorate or research), use {@link uni.Programme#classifyAward(double)}.
 * </p>
 *
 * @author Belén López Juárez
 * @see Grades
 * @see ResultsSummary
 */
public class AwardClassification {
	/** The final cumulative QCA the classification is based on. */
	private double finalQca;

	/**
	 * Creates an award classification.
	 *
	 * @param finalQca the final cumulative QCA, from 0.00 to 4.00
	 */
	public AwardClassification(double finalQca) {
		this.finalQca = finalQca;
	}

	/**
	 * Returns the classification name.
	 *
	 * @return the honours classification for the QCA, or a text saying there is
	 *         no honours classification if the QCA is below 2.00
	 */
	public String getClassification() {
		if (finalQca >= 3.30) {
			return "First Class Honours";
		} else if (finalQca >= 2.90) {
			return "Second Class Honours, Grade 1 (2.1)";
		} else if (finalQca >= 2.50) {
			return "Second Class Honours, Grade 2 (2.2)";
		} else if (finalQca >= 2.00) {
			return "Third Class Honours";
		} else {
			return "No honours classification (QCA below 2.00)";
		}
	}

	/**
	 * Checks if the QCA is within 0.10 below a higher classification (never
	 * applies to Third Class).
	 *
	 * @return true if the exam board may consider the higher classification
	 */
	public boolean isInDiscretionBand() {
		return (finalQca >= 3.20 && finalQca < 3.30) || (finalQca >= 2.80 && finalQca < 2.90)
				|| (finalQca >= 2.40 && finalQca < 2.50);
	}

	/**
	 * Returns the final QCA used.
	 *
	 * @return the final cumulative QCA
	 */
	public double getFinalQca() {
		return finalQca;
	}

	/**
	 * Returns the classification as readable text.
	 *
	 * @return the final QCA, the classification and, if it applies, a note about
	 *         the discretionary band
	 */
	@Override
	public String toString() {
		String text = "Final QCA: " + String.format("%.2f", finalQca) + "\n" + "Classification: "
				+ getClassification();
		if (isInDiscretionBand()) {
			text += "\n(Within the discretionary band: the exam board may consider the higher award.)";
		}
		return text;
	}
}
