package ui.faculty;

import java.util.ArrayList;
import java.util.Optional;

import app.App;
import ui.IMenu;
import ui.Input;
import uni.Department;
import uni.Module;
import uni.Programme;
import uni.ProgrammeModule;
import uni.Semester;
import uni.Student;
import uni.Term;

public class RecordResultMenu implements IMenu {
	private Department department;

	public RecordResultMenu(Department department) {
		this.department = department;
	}

	public void Open() throws Exception {
		System.out.println("===== RECORDING RESULT =====");

		Student student = Input.getStudent();
		Module module = Input.getModule();
		int year = Input.getInt("Year: ");
		int percentage = Input.getInt("Percentage (0-100): ", 0, 100);

		Programme programme = student.getProgramme();
		ProgrammeModule programmeModule = programme.findModule(module.getCode());
		Term term = programmeModule.getTerm();

		ArrayList<Semester> semesters = Semester.getSemesters(student.getStudentID(),
				Optional.of(term), year);
		if (semesters.size() > 1)
			throw new Exception(
					"Too many semesters for this student" + student + ". Fix the db.csv manually.");
		if (semesters.size() == 0) {
			Semester n = new Semester(year, term, student.getStudentID(), programme.getCode());
			semesters.add(n);
		}

		for (Semester semester : semesters) {
			semester.addModuleResult(module, ((double) percentage));
		}

		App.menu = new FacultyMenu(department);
	}
}
