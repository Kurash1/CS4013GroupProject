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

/**
 * Lets a faculty member record the result of a student in a module. The
 * semester (autumn or spring) comes from the place of the module in the
 * student's programme. The result is added to the matching {@link Semester} of
 * the student for that year, which is created if it does not exist yet. If the
 * student already has a result for the module in that semester, it is
 * replaced.
 *
 * @author Jesse Ranta
 * @author Belén López Juárez
 * @see Semester#addModuleResult(Module, Double)
 * @see ProgrammeModule
 * @see FacultyMenu
 */
public class RecordResultMenu implements IMenu {
	/** The department of the faculty member. */
	private Department department;

	/**
	 * Creates the menu.
	 *
	 * @param department the department of the logged-in faculty member
	 */
	public RecordResultMenu(Department department) {
		this.department = department;
	}

	/**
	 * Asks for the student, the module, the year of study and the percentage,
	 * records the result and returns to the faculty menu.
	 *
	 * @throws Exception if the student has more than one semester for the same
	 *                   year and term, which means the data file is wrong and has
	 *                   to be fixed by hand
	 */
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
