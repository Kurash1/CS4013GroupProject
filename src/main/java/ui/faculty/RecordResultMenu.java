package ui.faculty;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Module;
import uni.Student;

public class RecordResultMenu implements IMenu {
	private Department department;

	public RecordResultMenu(Department department) {
		this.department = department;
	}

	public void Open() {
		System.out.println("===== RECORDING RESULT =====");

		Student student = Input.getStudent();
		Module module = Input.getModule();
		System.out.println("1. Autumn");
		System.out.println("2. Spring");
		int semester = Input.getInt("Choice: ", 1, 2);
		int credits = Input.getInt("Module Credits: ", 0, Integer.MAX_VALUE);
		int percentage = Input.getInt("Percentage (0-100): ", 0, 100);

		App.menu = new FacultyMenu(department);
	}
}
