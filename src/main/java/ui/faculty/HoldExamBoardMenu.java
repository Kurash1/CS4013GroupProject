package ui.faculty;

import app.App;
import ui.IMenu;
import uni.Department;

public class HoldExamBoardMenu implements IMenu {
	private Department department;

	public HoldExamBoardMenu(Department department) {
		this.department = department;
	}

	public void Open() {
		System.out.println("===== AWARD CLASSIFICATION =====");
		System.out.println("Not Implemented Yet");

		App.menu = new FacultyMenu(department);
	}
}
