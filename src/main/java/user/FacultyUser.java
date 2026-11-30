package user;

import javax.crypto.SecretKey;

import sec.PasswordEncryption;
import ui.*;
import ui.faculty.FacultyMenu;
import uni.Department;
import db.*;

/**
 * A login account that belongs to a faculty member. It stores the username, the
 * encrypted password and the name of the department the faculty member works
 * in. After a successful login it opens the faculty menu for that department.
 *
 * @author Annie Kambili Mzembe
 * @see IUser
 * @see Department
 * @see FacultyMenu
 */
public class FacultyUser implements IUser {
	/** Name of the department the faculty member belongs to. */
	private String department;
	/** The username used to log in. */
	private String username;
	/** The password, encrypted with {@link #passwordSalt}. */
	private byte[] passwordHashed;
	/** The key used to encrypt this account's password. */
	private SecretKey passwordSalt;

	/**
	 * Creates an account with only a username and adds it to the list of users.
	 * It is used when loading accounts from the CSV file, which then sets the
	 * department and the password.
	 *
	 * @param username the username of the account
	 */
	protected FacultyUser(String username) {
		this.username = username;
		users.put(username, this);
	}

	/**
	 * Creates an account, encrypts the password with a new key and adds the
	 * account to the list of users.
	 *
	 * @param username   the username used to log in
	 * @param password   the password in plain text, which is not stored
	 * @param department name of the department the faculty member belongs to
	 * @throws Exception if the password cannot be encrypted
	 */
	public FacultyUser(String username, String password, String department) throws Exception {
		this.department = department;
		this.username = username;
		SecretKey key = PasswordEncryption.getNewKey();
		this.passwordHashed = PasswordEncryption.encrypt(password, key);
		this.passwordSalt = key;
		users.put(username, this);
	}

	/**
	 * Returns the stored department name.
	 *
	 * @return the name of the department of this faculty member
	 */
	public String getDepartmentName() {
		return department;
	}

	/**
	 * Assigns an existing department.
	 *
	 * @param department the name of the department
	 * @throws IllegalArgumentException if there is no department with that name
	 */
	public void setDepartment(String department) {
		if (Department.getDepartment(department) == null)
			throw new IllegalArgumentException("Unknown department");
		this.department = department;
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
	 * @return the faculty menu for the department of this account
	 */
	public IMenu getMenu() {
		return new FacultyMenu(Department.getDepartment(department));
	}

	/**
	 * Writes all faculty accounts to the CSV file. Each account becomes one line
	 * with its username, department, encrypted password and key. Accounts of
	 * other types are skipped.
	 *
	 * @param writer the CSV writer to write to
	 */
	public static void serialize(CSVWriter writer) {
		for (IUser user : users.values())
			if (user instanceof FacultyUser faculty) {
				writer.startObject("faculty-user");
				writer.writeString(faculty.username);
				writer.writeString(faculty.department);
				writer.writeBytes(faculty.passwordHashed);
				writer.writeKey(faculty.passwordSalt);
				writer.endObject();
			}
	}

	/**
	 * Reads one line of the CSV file and, if it is a faculty account, creates it
	 * and adds it to the list of users. Lines of other types are ignored.
	 *
	 * @param field one line of the CSV file
	 */
	public static void deserialize(CSVField field) {
		if (field.getType().equals("faculty-user") == false)
			return;

		FacultyUser user = new FacultyUser(field.getString(0));
		user.department = field.getString(1);
		user.passwordHashed = field.getBytes(2);
		user.passwordSalt = field.getKey(3);
	}

	/**
	 * Returns the account as readable text.
	 *
	 * @return the username and the department; the password is not included
	 */
	@Override
	public String toString() {
		return String.format("FacultyUser:\n\tUsername: %s\n\tDepartment: %s", username, department);
	}
}
