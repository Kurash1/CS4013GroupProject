package ui.student;

import app.App;
import ui.IMenu;
import uni.Student;

public class ProgrammeInformationMenu implements IMenu {
	private Student student;

	public ProgrammeInformationMenu(Student student) {
		this.student = student;
	}

	public void Open() {
		System.out.println("===== PROGRAMME INFORMATION =====");
		System.out.println("Not Implemented Yet");

		App.menu = new StudentMenu(student);
	}
}
