package sec;

import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/**
 * This class provides methods for encrypting and decrypting passwords using
 * the AES (Advanced Encryption Standard) algorithm. It also provides a method
 * for generating a new secret key used for encryption and decryption.
 *
 * @author Jesse Ranta
 */
public class PasswordEncryption {

	/**
	 * The encryption algorithm used by this class.
	 */
	private static final String ALGORITHM = "AES";

	/**
	 * Encrypts a password using the AES algorithm and the provided secret key.
	 *
	 * @param password the password to encrypt
	 * @param key      the secret key used for encryption
	 * @return the encrypted password as a byte array
	 * @throws Exception if the encryption process fails
	 */
	public static byte[] encrypt(String password, SecretKey key) throws Exception {
		Cipher cipher = Cipher.getInstance(ALGORITHM);
		cipher.init(Cipher.ENCRYPT_MODE, key);
		return cipher.doFinal(password.getBytes());
	}

	/**
	 * Decrypts an encrypted password using the AES algorithm and the provided
	 * secret key.
	 *
	 * @param encryptedPassword the encrypted password as a byte array
	 * @param key              the secret key used for decryption
	 * @return the original password as a String
	 * @throws Exception if the decryption process fails
	 */
	public static String decrypt(byte[] encryptedPassword, SecretKey key) throws Exception {
		Cipher cipher = Cipher.getInstance(ALGORITHM);
		cipher.init(Cipher.DECRYPT_MODE, key);
		byte[] decrypted = cipher.doFinal(encryptedPassword);
		return new String(decrypted);
	}

	/**
	 * Generates a new secret key for AES encryption and decryption.
	 *
	 * @return a newly generated AES secret key
	 * @throws Exception if the key generation process fails
	 */
	public static SecretKey getNewKey() throws Exception {
		KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
		SecureRandom secureRandom = new SecureRandom();
		keyGenerator.init(256, secureRandom);
		return keyGenerator.generateKey();
	}
}
