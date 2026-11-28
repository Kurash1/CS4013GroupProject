package ui.student;

import app.App;
import ui.IMenu;
import uni.Student;

public class RegisteredModulesMenu implements IMenu {
	private Student student;

	public RegisteredModulesMenu(Student student) {
		this.student = student;
	}

	public void Open() {
		System.out.println("===== REGISTERED MODULES =====");
		System.out.println("Not Implemented Yet");

		App.menu = new StudentMenu(student);
	}
}
