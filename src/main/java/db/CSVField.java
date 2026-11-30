package db;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 * This class provides methods for reading and decoding fields from a CSV record.
 * It allows retrieving different types of values, including integers, strings,
 * byte arrays, secret keys, ArrayLists and Maps. Encoded values are decoded
 * using Base64 when necessary.
 *
 * @author Annie Kambili Mzembe
 */
public class CSVField {
	/**
	 * The fields belonging to the current CSV record.
	 */
	private String[] fields;

	/**
	 * Creates a CSVField object using the provided array of fields.
	 *
	 * @param fields the array containing the fields of the CSV record
	 */
	public CSVField(String[] fields) {
		this.fields = fields;
	}

	/**
	 * Checks whether an optional field exists at the given index.
	 *
	 * @param index the index of the field to check
	 * @return true if the field exists, false otherwise
	 */
	public boolean hasField(int index) {
		return index >= 0 && index + 1 < fields.length;
	}

	/**
	 * Returns the type of the current CSV record.
	 *
	 * @return the type stored in the first field
	 */
	public String getType() {
		return fields[0];
	}

	/**
	 * Returns the field at the given index, excluding the type field.
	 *
	 * @param index the index of the field to retrieve
	 * @return the field as a string
	 */
	private String get(int index) {
		return fields[index + 1];
	}

	/**
	 * Retrieves an integer value from the specified field.
	 *
	 * @param index the index of the field to retrieve
	 * @return the decoded integer value
	 */
	public int getInt(int index) {
		return Integer.parseInt(getString(index));
	}

	/**
	 * Retrieves a string value from the specified field by decoding its
	 * Base64 representation and converting it to UTF-8.
	 *
	 * @param index the index of the field to retrieve
	 * @return the decoded string value
	 */
	public String getString(int index) {
		return new String(getBytes(index), StandardCharsets.UTF_8);
	}

	/**
	 * Retrieves a byte array from the specified field by decoding its
	 * Base64 representation.
	 *
	 * @param index the index of the field to retrieve
	 * @return the decoded byte array
	 */
	public byte[] getBytes(int index) {
		return Base64.getDecoder().decode(get(index));
	}

	/**
	 * Retrieves a secret key from the specified field using its decoded
	 * byte representation.
	 *
	 * @param index the index of the field to retrieve
	 * @return the secret key reconstructed using the AES algorithm
	 */
	public SecretKey getKey(int index) {
		return new SecretKeySpec(getBytes(index), "AES");
	}

	/**
	 * Retrieves an ArrayList of strings from the specified field. Each element
	 * is decoded from Base64 and added to the returned list.
	 *
	 * @param index the index of the field to retrieve
	 * @return an ArrayList containing the decoded strings
	 */
	public ArrayList<String> getArrayList(int index) {
		String field = fields[index + 1];
		String[] values = field.split(",");
		ArrayList<String> arr = new ArrayList<String>();

		for (String value : values) {
			arr.add(decodeString(value));
		}

		return arr;
	}

	/**
	 * Decodes a Base64-encoded string and converts it to UTF-8.
	 *
	 * @param value the encoded string to decode
	 * @return the decoded string
	 */
	private String decodeString(String value) {
		return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
	}

	/**
	 * Retrieves a Map containing string keys and double values from the
	 * specified field. Each entry is decoded from Base64 and added to the Map.
	 *
	 * @param index the index of the field to retrieve
	 * @return a Map containing the decoded string keys and double values
	 */
	public Map<String, Double> getMapStringDouble(int index) {
		String field = fields[index + 1];
		String[] entries = field.split(",");
		Map<String, Double> map = new HashMap<>();

		for (String entry : entries) {
			String[] parts = entry.split(":");
			String key = decodeString(parts[0]);
			Double value = Double.parseDouble(decodeString(parts[1]));

			map.put(key, value);
		}

		return map;
	}
}
