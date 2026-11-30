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

public class AcademicTranscriptMenu implements IMenu {
	private Student student;
	private IMenu returnMenu;

	public AcademicTranscriptMenu(Student student, IMenu returnMenu) {
		this.student = student;
		this.returnMenu = returnMenu;
	}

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
