package ui.student;

import java.util.ArrayList;
import java.util.Optional;

import app.App;
import ui.IMenu;
import uni.Semester;
import uni.Student;
import view.AwardClassification;
import view.Progression;
import view.ResultsSummary;
import view.Transcript;

/**
 * Shows a student their academic transcript: their personal details, their
 * programme, the results of every semester, the cumulative QCA, the progression
 * status and the award classification.
 *
 * <p>
 * The results are read from the student's {@link Semester} records. The QCA,
 * the progression decision and the award classification are calculated from
 * them with {@link ResultsSummary}, {@link Progression} and
 * {@link AwardClassification}.
 * </p>
 *
 * @author Jesse Ranta
 * @see Transcript
 * @see ResultsSummary
 * @see StudentMenu
 */
public class AcademicTranscriptMenu implements IMenu {
	/** The student whose transcript is shown. */
	private Student student;
	/** The menu to go back to after the transcript has been shown. */
	private IMenu returnMenu;

	/**
	 * Creates the menu.
	 *
	 * @param student    the student whose transcript is shown
	 * @param returnMenu the menu to go back to after the transcript is shown, so
	 *                   the same menu can be used by a student and by faculty
	 */
	public AcademicTranscriptMenu(Student student, IMenu returnMenu) {
		this.student = student;
		this.returnMenu = returnMenu;
	}

	/**
	 * Builds the transcript of the student from all their semesters, prints it and
	 * goes back to the menu given in the constructor.
	 *
	 * @throws Exception if the transcript cannot be generated
	 */
	public void Open() throws Exception {
		System.out.println("===== ACADEMIC TRANSCRIPT =====");

		ArrayList<Semester> semesters = Semester.getSemesters(student.getStudentID(), Optional.empty(), null);
		ResultsSummary summary = ResultsSummary.of(student.getStudentID(), null);

		AwardClassification classification = new AwardClassification(summary.getQca());
		Progression progression = summary.getProgression();

		Transcript transcript = new Transcript(student, student.getProgramme(), progression,
				classification);

		for (Semester semester : semesters) {
			transcript.addSemester(semester);
		}

		System.out.println(transcript.generateTranscript());

		App.menu = returnMenu;
	}
}
