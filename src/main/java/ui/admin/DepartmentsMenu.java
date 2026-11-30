package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;

/**
 * Menu for administrators to list, view, rename and create departments, and
 * to add modules and existing programmes to a department.
 *
 * @author Annie Kambili Mzembe
 * @see uni.Department
 * @see AdminMenu
 */
public class DepartmentsMenu implements IMenu {
	/**
	 * Shows the options and carries out the one that the administrator chooses.
	 *
	 * @throws Exception if an action of the menu fails
	 */
	public void Open() throws Exception {
		System.out.println("===== DEPARTMENTS MENU =====");
		System.out.println("1. List Departments");
		System.out.println("2. View Department");
		System.out.println("3. New Department");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 3);

		if (choice == 0) {
			App.menu = new AdminMenu();
		} else if (choice == 1) {
			ListDepartments();
		} else if (choice == 2) {
			ViewDepartment();
		} else if (choice == 3) {
			NewDepartment();
		}
	}

	/**
	 * Prints the name of every department.
	 */
	private void ListDepartments() {
		System.out.println();
		for (Department department : Department.getDepartments()) {
			System.out.println(department.getName());
		}
	}

	/**
	 * Shows one department and lets the administrator add a module, register an
	 * existing programme or rename it. A programme can only be registered in the
	 * department it belongs to.
	 */
	private void ViewDepartment() {
		Department department = Input.getDepartment();
		System.out.println();
		System.out.println(department);
		System.out.println("1. Add Module");
		System.out.println("2. Register Existing Programme");
		System.out.println("3. Rename Department");
		System.out.println("0. Return to Departments Menu");
		int choice = Input.getInt("Choice: ", 0, 3);

		if (choice == 3) {
			try {
				department.setName(Input.getString("New Name: "));
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
		} else if (choice == 1) {
			department.addModule(Input.getModule().getCode());
		} else if (choice == 2) {
			uni.Programme programme = Input.getProgramme();
			if (programme.getDepartment() == department) {
				department.addProgramme(programme.getCode());
			} else {
				System.out.println("Programme belongs to another department.");
			}
		}
	}

	/**
	 * Creates a department. It asks for a name until one that is not in use is
	 * typed.
	 *
	 * @throws Exception if the department cannot be created
	 */
	private void NewDepartment() throws Exception {
		String name = Input.getString("Name: ");
		while (Department.departments.containsKey(name))
			name = Input.getString("A department with that name already exists, try again.\nName: ");

		new Department(name);
	}
}
