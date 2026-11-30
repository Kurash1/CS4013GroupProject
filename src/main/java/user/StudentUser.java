package user;

import javax.crypto.SecretKey;

import db.*;
import sec.PasswordEncryption;
import ui.*;
import ui.student.StudentMenu;
import uni.*;

/**
 * A login account that belongs to a student. It stores the username, the
 * encrypted password and the ID of the student the account gives access to.
 * After a successful login it opens the student menu for that student.
 *
 * @author Annie Kambili Mzembe
 * @see IUser
 * @see Student
 * @see StudentMenu
 */
public class StudentUser implements IUser {
	/** The username used to log in. */
	public String username;
	/** ID of the student this account belongs to. */
	private String student;
	/** The password, encrypted with {@link #passwordSalt}. */
	private byte[] passwordHashed;
	/** The key used to encrypt this account's password. */
	private SecretKey passwordSalt;

	/**
	 * Creates an account with only a username and adds it to the list of users.
	 * It is used when loading accounts from the CSV file, which then sets the
	 * password and the student.
	 *
	 * @param username the username of the account
	 */
	protected StudentUser(String username) {
		this.username = username;
		users.put(username, this);
	}

	/**
	 * Creates an account, encrypts the password with a new key and adds the
	 * account to the list of users.
	 *
	 * @param username the username used to log in
	 * @param password the password in plain text, which is not stored
	 * @param student  ID of the student this account belongs to
	 * @throws Exception if the password cannot be encrypted
	 */
	public StudentUser(String username, String password, String student) throws Exception {
		this.username = username;
		this.student = student;
		SecretKey key = PasswordEncryption.getNewKey();
		this.passwordHashed = PasswordEncryption.encrypt(password, key);
		this.passwordSalt = key;
		users.put(username, this);
	}

	/**
	 * Returns the username.
	 *
	 * @return the username used to log in
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Returns the student this account belongs to.
	 *
	 * @return the student, or null if there is no student with the stored ID
	 */
	public Student getStudent() {
		return Student.getStudent(student);
	}

	/**
	 * Replaces the password and generates a fresh key.
	 *
	 * @param password the new password in plain text
	 * @throws IllegalArgumentException if the password is null or blank
	 * @throws Exception                if the password cannot be encrypted
	 */
	public void setPassword(String password) throws Exception {
		if (password == null || password.isBlank())
			throw new IllegalArgumentException("Password required");
		SecretKey key = PasswordEncryption.getNewKey();
		byte[] hash = PasswordEncryption.encrypt(password, key);
		passwordHashed = hash;
		passwordSalt = key;
	}

	/**
	 * Returns the encrypted password, which is what a login attempt is compared
	 * with.
	 *
	 * @return the encrypted password
	 */
	public byte[] getPasswordHashed() {
		return passwordHashed;
	}

	/**
	 * Returns the key that was used to encrypt the password.
	 *
	 * @return the key of this account
	 */
	public SecretKey getPasswordSalt() {
		return passwordSalt;
	}

	/**
	 * Returns the menu to show after this user has logged in.
	 *
	 * @return the student menu for the student of this account
	 */
	public IMenu getMenu() {
		return new StudentMenu(getStudent());
	}

	/**
	 * Writes all student accounts to the CSV file. Each account becomes one line
	 * with its username, encrypted password, key and student ID. Accounts of
	 * other types are skipped.
	 *
	 * @param writer the CSV writer to write to
	 */
	public static void serialize(CSVWriter writer) {
		for (IUser user : users.values())
			if (user instanceof StudentUser student) {
				writer.startObject("student-user");
				writer.writeString(student.username);
				writer.writeBytes(student.passwordHashed);
				writer.writeKey(student.passwordSalt);
				writer.writeString(student.student);
				writer.endObject();
			}
	}

	/**
	 * Reads one line of the CSV file and, if it is a student account, creates it
	 * and adds it to the list of users. Lines of other types are ignored.
	 *
	 * @param field one line of the CSV file
	 */
	public static void deserialize(CSVField field) {
		if (field.getType().equals("student-user") == false)
			return;

		StudentUser user = new StudentUser(field.getString(0));
		user.passwordHashed = field.getBytes(1);
		user.passwordSalt = field.getKey(2);
		user.student = field.getString(3);
	}

	/**
	 * Returns the account as readable text.
	 *
	 * @return the username and the student ID; the password is not included
	 */
	@Override
	public String toString() {
		return String.format("StudentUser\n\tUsername: %s\n\tStudentID: %s", username, student);
	}
}
