package user;

import javax.crypto.SecretKey;

import db.*;
import sec.PasswordEncryption;
import ui.*;
import ui.admin.AdminMenu;

/**
 * A login account that belongs to an administrator. It stores the username and
 * the encrypted password. After a successful login it opens the administrator
 * menu.
 *
 * @author Annie Kambili Mzembe
 * @see IUser
 * @see AdminMenu
 */
public class AdminUser implements IUser {
	/** The username used to log in. */
	public String username;
	/** The password, encrypted with {@link #passwordSalt}. */
	private byte[] passwordHashed;
	/** The key used to encrypt this account's password. */
	private SecretKey passwordSalt;

	/**
	 * Creates an account with only a username and adds it to the list of users.
	 * It is used when loading accounts from the CSV file, which then sets the
	 * password.
	 *
	 * @param username the username of the account
	 */
	protected AdminUser(String username) {
		this.username = username;
		users.put(username, this);
	}

	/**
	 * Creates an account, encrypts the password with a new key and adds the
	 * account to the list of users.
	 *
	 * @param username the username used to log in
	 * @param password the password in plain text, which is not stored
	 * @throws Exception if the password cannot be encrypted
	 */
	public AdminUser(String username, String password) throws Exception {
		this.username = username;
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
	 * @return the administrator menu
	 */
	public IMenu getMenu() {
		return new AdminMenu();
	}

	/**
	 * Writes all administrator accounts to the CSV file. Each account becomes one
	 * line with its username, encrypted password and key. Accounts of other types
	 * are skipped.
	 *
	 * @param writer the CSV writer to write to
	 */
	public static void serialize(CSVWriter writer) {
		for (IUser user : users.values())
			if (user instanceof AdminUser admin) {
				writer.startObject("admin-user");
				writer.writeString(admin.username);
				writer.writeBytes(admin.passwordHashed);
				writer.writeKey(admin.passwordSalt);
				writer.endObject();
			}
	}

	/**
	 * Reads one line of the CSV file and, if it is an administrator account,
	 * creates it and adds it to the list of users. Lines of other types are
	 * ignored.
	 *
	 * @param field one line of the CSV file
	 */
	public static void deserialize(CSVField field) {
		if (field.getType().equals("admin-user") == false)
			return;

		AdminUser user = new AdminUser(field.getString(0));
		user.passwordHashed = field.getBytes(1);
		user.passwordSalt = field.getKey(2);
	}

	/**
	 * Returns the account as readable text.
	 *
	 * @return the username; the password is not included
	 */
	@Override
	public String toString() {
		return String.format("AdminUser\n\tUsername: %s", username);
	}
}
