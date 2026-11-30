package user;

import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import sec.PasswordEncryption;
import ui.*;

/**
 * A login account of the system. Every kind of user (administrator, faculty
 * member or student) implements this interface, so the login menu can treat
 * them all in the same way: it finds the account by username, checks the
 * password and then opens the menu that belongs to that kind of user.
 *
 * <p>
 * The interface also keeps the list of all accounts, and the check of a login
 * attempt.
 * </p>
 *
 * @author Annie Kambili Mzembe
 * @see AdminUser
 * @see FacultyUser
 * @see StudentUser
 * @see LoginMenu
 */
public interface IUser {
	/**
	 * Returns the username of the account.
	 *
	 * @return the username used to log in
	 */
	public String getUsername();

	/**
	 * Replaces the password using the existing encryption scheme.
	 *
	 * @param password the new password in plain text
	 * @throws Exception if the password is invalid or cannot be encrypted
	 */
	public void setPassword(String password) throws Exception;

	/**
	 * Returns the encrypted password, which is what a login attempt is compared
	 * with.
	 *
	 * @return the encrypted password
	 */
	public byte[] getPasswordHashed();

	/**
	 * Returns the key that was used to encrypt the password.
	 *
	 * @return the key of this account
	 */
	public SecretKey getPasswordSalt();

	/**
	 * Returns the menu to show after this user has logged in. Each kind of user
	 * has its own menu.
	 *
	 * @return the menu for this user
	 */
	public IMenu getMenu();

	/** All accounts of all kinds, indexed by username. */
	public static Map<String, IUser> users = new HashMap<String, IUser>();

	/**
	 * Finds an account by username.
	 *
	 * @param username the username to look for
	 * @return the account, or null if there is none with that username
	 */
	public static IUser getUser(String username) {
		return users.getOrDefault(username, null);
	}

	/**
	 * Checks a login attempt. The attempted password is encrypted with the key of
	 * the account and compared with the stored encrypted password.
	 *
	 * @param user     the account that is trying to log in
	 * @param password the password that was typed, in plain text
	 * @return true if the password is correct, false otherwise
	 * @throws Exception if the password cannot be encrypted
	 */
	public static boolean tryLogin(IUser user, String password) throws Exception {
		SecretKey salt = user.getPasswordSalt();
		byte[] encryptedAttempt = PasswordEncryption.encrypt(password, salt);

		byte[] hash = user.getPasswordHashed();

		if (MessageDigest.isEqual(encryptedAttempt, hash))
			return true;
		return false;
	}
}
