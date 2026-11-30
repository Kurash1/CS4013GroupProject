package ui.admin;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Module;
import uni.Programme;
import uni.Term;
import uni.programmes.PostgraduateProgramme;
import uni.programmes.ResearchProgramme;
import uni.programmes.UndergraduateProgramme;

/**
 * Menu for administrators to list, view, edit and create programmes, and to
 * add modules to a programme and assign students to it.
 *
 * @author Annie Kambili Mzembe
 * @see uni.Programme
 * @see AdminMenu
 */
public class ProgrammesMenu implements IMenu {
	/**
	 * Shows the options and carries out the one that the administrator chooses.
	 */
	public void Open() {
		System.out.println("===== PROGRAMMES MENU =====");
		System.out.println("1. List Programmes");
		System.out.println("2. View Programme");
		System.out.println("3. New Programme");
		System.out.println("4. Add Module to Programme");
		System.out.println("0. Exit");

		int choice = Input.getInt("Choice: ", 0, 4);

		if (choice == 0) {
			App.menu = new AdminMenu();
		} else if (choice == 1) {
			ListProgrammes();
		} else if (choice == 2) {
			ViewProgramme();
		} else if (choice == 3) {
			NewDepartment();
		} else if (choice == 4) {
			AddModuleToProgramme();
		}
	}

	/**
	 * Prints the code of every programme.
	 */
	public void ListProgrammes() {
		System.out.println();
		for (Programme programme : Programme.programmes.values()) {
			System.out.println(programme.getCode());
		}
	}

	/**
	 * Shows one programme with its modules and lets the administrator add a
	 * module, change the title, the duration or the department, assign a student
	 * or list the students of the programme.
	 */
	public void ViewProgramme() {
		Programme programme = Input.getProgramme();
		System.out.println();
		System.out.println(programme);
		System.out.println("Department: " + programme.getDepartment());
		System.out.println("Type: " + programme.getType());
		for (uni.ProgrammeModule entry : programme.getModules().values())
			System.out.println(entry);

		System.out.println("1. Add Module to this Programme");
		System.out.println("2. Edit Title");
		System.out.println("3. Edit Duration");
		System.out.println("4. Change Department");
		System.out.println("5. Assign Student");
		System.out.println("6. List Students");
		System.out.println("0. Return to Programmes Menu");

		int choice = Input.getInt("Choice: ", 0, 6);
		if (choice == 1)
			AddModuleToProgramme(programme);

		try {
			if (choice == 2)
				programme.setTitle(Input.getString("New Title: "));
			else if (choice == 3)
				programme.setDurationYears(Input.getInt("Years: ", 1, 8));
			else if (choice == 4)
				programme.setDepartment(Input.getDepartment().getName());
			else if (choice == 5)
				programme.addStudent(Input.getStudent());
			else if (choice == 6)
				for (uni.Student student : programme.getStudents())
					System.out.println(student.getStudentID());
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}

	/**
	 * Creates a programme (the name of the method is not accurate, it does not
	 * create a department). It asks for a code that is not in use, the title, the
	 * department, the duration and the type of programme (undergraduate,
	 * postgraduate or research).
	 */
	public void NewDepartment() {
		String code = Input.getString("Programme Code: ");
		while (Programme.programmes.containsKey(code))
			code = Input.getString(
					"A programme with that code already exists, try again.\nProgramme Code: ");
		String title = Input.getString("Title: ");
		Department department = Input.getDepartment();
		int duration = Input.getInt("Duration years: ", 1, Integer.MAX_VALUE);

		System.out.println("1. Undergraduate Programme");
		System.out.println("2. Postgraduate Programme");
		System.out.println("3. Research Programme");
		int choice = Input.getInt("Choice: ", 1, 3);

		if (choice == 1) {
			new UndergraduateProgramme(code, title, department.getName(), duration);
		} else if (choice == 2) {
			System.out.println("1. Taught Masters");
			System.out.println("2. Professional Doctorate");
			int choice2 = Input.getInt("Choice: ", 1, 2);
			String type = choice2 == 1 ? "TAUGHT_MASTERS" : "PROFESSIONAL_DOCTORATE";

			new PostgraduateProgramme(code, title, type, department.getName(), duration);
		} else if (choice == 3) {
			System.out.println("1. Research Masters");
			System.out.println("2. PHD");
			int choice2 = Input.getInt("Choice: ", 1, 2);
			if (choice2 == 1) {
				new ResearchProgramme(code, title, "RESEARCH_MASTERS", department.getName(), duration,
						false);
			} else if (choice2 == 2) {
				System.out.println("1. It is Structured");
				System.out.println("2. It is not Structured");
				int choice3 = Input.getInt("Choice: ", 1, 2);
				new ResearchProgramme(code, title, "PHD", department.getName(), duration, choice3 == 1);
			}
		}
	}

	/**
	 * Asks for a programme and adds a module to it.
	 */
	public void AddModuleToProgramme() {
		AddModuleToProgramme(Input.getProgramme());
	}

	/**
	 * Adds a module to the selected programme. It asks for the module, the year of
	 * study and the semester. Nothing is added if the module is already in the
	 * programme.
	 *
	 * @param programme the programme to add the module to
	 */
	private void AddModuleToProgramme(Programme programme) {
		Module module = Input.getModule();
		if (programme.findModule(module.getCode()) != null) {
			System.out.println("Module already belongs to this programme.");
			return;
		}

		int duration = programme.getDurationYears();
		int year = Input.getInt(String.format("Year of Study (1-%d): ", duration), 1, duration);

		System.out.println("1. Autumn");
		System.out.println("2. Spring");
		int termChoice = Input.getInt("Choice: ", 1, 2);
		Term term = termChoice == 1 ? Term.AUTUMN : Term.SPRING;

		programme.addModule(module.getCode(), year, term);
	}
}
