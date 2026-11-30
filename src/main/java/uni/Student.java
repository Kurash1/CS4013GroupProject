package uni;
import java.util.HashMap;

import db.CSVField;
import db.CSVWriter;
import java.util.ArrayList;

/**
 * Stores the personal and contact information for one student, It also stores the student's programme and selected optional modules. The student ID
 * is exposed for reading but has no public setter.
 * @author Annie Kambili Mzembe
 * @see ui.student.StudentMenu
 */

public class Student {
	/** Student data. */
	private String studentID;
	private String firstName;
	private String lastName;
	private String email;
	private String termTimeAddress;
	private String correspondenceAddress;
	private String phoneNumber;

	private String programmeCode;
	/** Codes of the optional modules the student has selected. */
	private ArrayList<String> optionalModuleCodes = new ArrayList<>();
	/** All students, indexed by student ID. */
	public static HashMap<String, Student> students = new HashMap<String, Student>();

	/**
	 * Creates a Student instance and initialises its supplied references or values.
	 * 
	 * @param firstName             student’s first name
	 * @param lastName              student’s last name
	 * @param studentID             unique student identifier
	 * @param email                 student email address
	 * @param termTimeAddress       term-time postal address
	 * @param correspondenceAddress correspondence postal address
	 * @param phoneNumber           contact telephone number
	 * @param programmeCode         code of an existing programme
	 */

	public Student(String firstName, String lastName, String studentID,
			String email, String termTimeAddress,
			String correspondenceAddress, String phoneNumber, String programmeCode) {

		this.firstName = firstName;
		this.lastName = lastName;
		this.studentID = studentID;
		this.email = email;
		this.termTimeAddress = termTimeAddress;
		this.correspondenceAddress = correspondenceAddress;
		this.phoneNumber = phoneNumber;
		setProgramme(programmeCode);
		students.put(studentID, this);
	}

	protected Student(String studentID) {
		this.studentID = studentID;
		students.put(studentID, this);
	}

	/**
	 * Returns the stored programme code, or null for legacy unassigned students.
	 * @return the programme code, or null if unassigned.
	 */
	public String getProgrammeCode() {
		return programmeCode;
	}

	public ArrayList<String> getOptionalModuleCodes() {
		return new ArrayList<>(optionalModuleCodes);
	}
	
	public boolean hasSelectedOptional(String moduleCode) {
		return optionalModuleCodes.contains(moduleCode);
	}

	/**
	 * Selects an optional module of the student's programme.
	 *
	 * @param moduleCode code of the module
	 * @throws IllegalArgumentException if the module is not an optional module of
	 *                                  the student's programme
	 */
	public void selectOptional(String moduleCode) {
		Programme p = getProgramme();
		ProgrammeModule entry = p == null ? null : p.findModule(moduleCode);
		if (entry == null || !entry.isOptional()) {
			throw new IllegalArgumentException("Not an optional module of this programme");
		}
		String code = entry.getModule().getCode();
		if (!optionalModuleCodes.contains(code)) {
			optionalModuleCodes.add(code);
		}
	}
	
	public void deselectOptional(String moduleCode) {
		optionalModuleCodes.remove(moduleCode);
	}

	/** Resolves the programme after loading. */
	public Programme getProgramme() {
		return Programme.getProgramme(programmeCode);
	}

	/** Assigns an existing programme. 
	* @param code
	* @throws IllegalArgumentException if no such programme exists.
	*/
	public void setProgramme(String code) {
		Programme p = Programme.getProgramme(code);
		if (p == null)
			throw new IllegalArgumentException("Unknown programme");
		programmeCode = p.getCode();
	}

	public static void serialize(CSVWriter writer) {
		for (Student student : students.values()) {
			writer.startObject("student");
			writer.writeString(student.studentID);
			writer.writeString(student.firstName);
			writer.writeString(student.lastName);
			writer.writeString(student.email);
			writer.writeString(student.termTimeAddress);
			writer.writeString(student.correspondenceAddress);
			writer.writeString(student.phoneNumber);
			writer.writeString(student.programmeCode == null ? "" : student.programmeCode);
			writer.writeArrayList(student.optionalModuleCodes);
			writer.endObject();
		}
	}

	public static void deserialize(CSVField field) {
		if (field.getType().equals("student") == false)
			return;

		Student student = new Student(field.getString(0));
		student.firstName = field.getString(1);
		student.lastName = field.getString(2);
		student.email = field.getString(3);
		student.termTimeAddress = field.getString(4);
		student.correspondenceAddress = field.getString(5);
		student.phoneNumber = field.getString(6);
		if (field.hasField(7)) {
			String code = field.getString(7);
			student.programmeCode = code.isEmpty() ? null : code;
		}
		if (field.hasField(8)) {
			for (String code : field.getArrayList(8)) {
				if (!code.isEmpty()) {
					student.optionalModuleCodes.add(code);
				}
			}
		}
	}

	public static Student getStudent(String studentID) {
		return students.getOrDefault(studentID, null);
	}

	/**
	 * Returns first name.
	 * 
	 * @return the requested text value
	 */

	public String getFirstName() {
		return firstName;
	}

	/**
	 * Returns last name.
	 * 
	 * @return the requested text value
	 */

	public String getLastName() {
		return lastName;
	}

	/**
	 * Returns student id.
	 * 
	 * @return the requested text value
	 */

	public String getStudentID() {
		return studentID;
	}

	/**
	 * Returns email.
	 * 
	 * @return the requested text value
	 */

	public String getEmail() {
		return email;
	}

	/**
	 * Returns term time address.
	 * 
	 * @return the requested text value
	 */

	public String getTermTimeAddress() {
		return termTimeAddress;
	}

	/**
	 * Returns correspondence address.
	 * 
	 * @return the requested text value
	 */

	public String getCorrespondenceAddress() {
		return correspondenceAddress;
	}

	/**
	 * Returns phone number.
	 * 
	 * @return the requested text value
	 */

	public String getPhoneNumber() {
		return phoneNumber;
	}

	/**
	 * Updates first name.
	 * 
	 * @param firstName student’s first name
	 */

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * Updates last name.
	 * 
	 * @param lastName student’s last name
	 */

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * Updates email.
	 * 
	 * @param email student email address
	 */

	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * Updates term time address.
	 * 
	 * @param termTimeAddress term-time postal address
	 */

	public void setTermTimeAddress(String termTimeAddress) {
		this.termTimeAddress = termTimeAddress;
	}

	/**
	 * Updates correspondence address.
	 * 
	 * @param correspondenceAddress correspondence postal address
	 */

	public void setCorrespondenceAddress(String correspondenceAddress) {
		this.correspondenceAddress = correspondenceAddress;
	}

	/**
	 * Updates phone number.
	 * 
	 * @param phoneNumber contact telephone number
	 */

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	/**
	 * Returns the student's details as readable text.
	 * 
	 * @return a readable summary of this object
	 * @throws Exception.
	 */

	public String displayStudentDetails() throws Exception {
		return "Student Details\n" +
				"Student ID: " + studentID + "\n" +
				"First Name: " + firstName + "\n" +
				"Last Name: " + lastName + "\n" +
				"Email: " + email + "\n" +
				"Term-Time Address: " + termTimeAddress + "\n" +
				"Correspondence Address: " + correspondenceAddress + "\n" +
				"Phone Number: " + phoneNumber;
	}
}

// Intergration with StudentMenu, Semester, Transcript, StudentRecordsSystem
// (Member 4).
