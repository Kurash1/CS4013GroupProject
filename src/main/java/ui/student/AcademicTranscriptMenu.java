package ui.student;

import app.App;
import ui.IMenu;
import uni.Student;

public class AcademicTranscriptMenu implements IMenu {
	private Student student;

	public AcademicTranscriptMenu(Student student) {
		this.student = student;
	}

	public void Open() {
		System.out.println("===== ACADEMIC TRANSCRIPT =====");
		System.out.println("Not Implemented Yet");

		App.menu = new StudentMenu(student);
	}
}
