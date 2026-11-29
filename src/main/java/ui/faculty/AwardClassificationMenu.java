package ui.faculty;

import app.App;
import ui.IMenu;
import uni.Department;

public class AwardClassificationMenu implements IMenu {
	private Department department;

	public AwardClassificationMenu(Department department) {
		this.department = department;
	}

	public void Open() {
		System.out.println("===== AWARD CLASSIFICATION =====");
		System.out.println("Not Implemented Yet");

		App.menu = new FacultyMenu(department);
	}
}
