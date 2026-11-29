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

public class ProgrammesMenu implements IMenu {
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

	public void ListProgrammes() {
		System.out.println();
		for (Programme programme : Programme.programmes.values()) {
			System.out.println(programme.getCode());
		}
	}

	public void ViewProgramme() {
		Programme programme = Input.getProgramme();
		System.out.println();
		System.out.println(programme.toString());
	}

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

	public void AddModuleToProgramme() {
		Programme programme = Input.getProgramme();
		Module module = Input.getModule();

		int duration = programme.getDurationYears();
		int year = Input.getInt(String.format("Year of Study (1-%d): ", duration), 1, duration);

		System.out.println("1. Autumn");
		System.out.println("2. Spring");
		int termChoice = Input.getInt("Choice: ");
		Term term = termChoice == 1 ? Term.AUTUMN : Term.SPRING;

		programme.addModule(module.getCode(), year, term);
	}
}
