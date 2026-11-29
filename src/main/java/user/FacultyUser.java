package user;

import javax.crypto.SecretKey;

import sec.PasswordEncryption;
import ui.*;
import ui.faculty.FacultyMenu;
import uni.Department;
import db.*;

public class FacultyUser implements IUser {
	private String department;
	private String username;
	private byte[] passwordHashed;
	private SecretKey passwordSalt;

	protected FacultyUser(String username) {
		this.username = username;
		users.put(username, this);
	}

	public FacultyUser(String username, String password, String department) throws Exception {
		this.department = department;
		this.username = username;
		SecretKey key = PasswordEncryption.getNewKey();
		this.passwordHashed = PasswordEncryption.encrypt(password, key);
		this.passwordSalt = key;
		users.put(username, this);
	}

	public String getUsername() {
		return username;
	}

	public byte[] getPasswordHashed() {
		return passwordHashed;
	}

	public SecretKey getPasswordSalt() {
		return passwordSalt;
	}

	public IMenu getMenu() {
		return new FacultyMenu(Department.getDepartment(department));
	}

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

	public static void deserialize(CSVField field) {
		if (field.getType().equals("faculty-user") == false)
			return;

		FacultyUser user = new FacultyUser(field.getString(0));
		user.department = field.getString(1);
		user.passwordHashed = field.getBytes(2);
		user.passwordSalt = field.getKey(3);
	}

	@Override
	public String toString() {
		return String.format("FacultyUser:\n\tUsername: %s\n\tDepartment: %s", username, department);
	}
}
