package ui.student;

import app.App;
import ui.IMenu;
import uni.Student;

public class OptionalModulesMenu implements IMenu {
	private Student student;

	public OptionalModulesMenu(Student student) {
		this.student = student;
	}

	public void Open() {
		System.out.println("===== OPTIONAL MODULE SELECTION =====");
		System.out.println("Not Implemented Yet");

		App.menu = new StudentMenu(student);
	}
}
