package ui.faculty;

import app.App;
import ui.IMenu;
import uni.Department;

public class SemesterQCAMenu implements IMenu {
	private Department department;

	public SemesterQCAMenu(Department department) {
		this.department = department;
	}

	public void Open() {
		System.out.println("===== AWARD CLASSIFICATION =====");
		System.out.println("Not Implemented Yet");

		App.menu = new FacultyMenu(department);
	}
}
