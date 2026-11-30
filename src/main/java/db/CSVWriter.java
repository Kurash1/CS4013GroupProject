package db;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Map;

import javax.crypto.SecretKey;

/**
 * This class builds CSV-formatted data by appending different types of values
 * to a StringBuilder. Values are encoded using Base64 to allow them to be
 * stored in the CSV format. It supports writing integers, strings, byte arrays,
 * secret keys, ArrayLists and Maps.
 *
 * @author Annie Kambili Mzembe
 */
public class CSVWriter {
	/**
	 * The StringBuilder used to construct the CSV data.
	 */
	private StringBuilder builder;

	/**
	 * Creates a new CSVWriter with an empty StringBuilder.
	 */
	public CSVWriter() {
		builder = new StringBuilder();
	}

	/**
	 * Encodes a string using Base64 and appends it to the CSV data.
	 *
	 * @param value the string to encode and append
	 */
	private void append(String value) {
		builder.append(Base64.getEncoder().encodeToString(
				value.getBytes(StandardCharsets.UTF_8)));
	}

	/**
	 * Appends a semicolon separator followed by the Base64-encoded value
	 * to the CSV data.
	 *
	 * @param value the string to encode and append
	 */
	private void write(String value) {
		builder.append(";");
		append(value);
	}

	/**
	 * Appends a semicolon separator followed by the Base64-encoded byte array
	 * to the CSV data.
	 *
	 * @param value the byte array to encode and append
	 */
	public void writeBytes(byte[] value) {
		builder.append(";");
		builder.append(Base64.getEncoder().encodeToString(value));
	}

	/**
	 * Starts a new object by appending its type to the CSV data.
	 *
	 * @param type the type of the object being written
	 */
	public void startObject(String type) {
		builder.append(type);
	}

	/**
	 * Ends the current object by appending a newline character.
	 */
	public void endObject() {
		builder.append("\n");
	}

	/**
	 * Writes an integer value to the CSV data.
	 *
	 * @param value the integer value to write
	 */
	public void writeInt(int value) {
		write(String.valueOf(value));
	}

	/**
	 * Appends a double value to the CSV data as a string.
	 *
	 * @param value the double value to append
	 */
	public void append(double value) {
		append(String.valueOf(value));
	}

	/**
	 * Writes a string value to the CSV data.
	 *
	 * @param value the string value to write
	 */
	public void writeString(String value) {
		write(value);
	}

	/**
	 * Writes a secret key to the CSV data using its encoded byte representation.
	 *
	 * @param key the secret key to write
	 */
	public void writeKey(SecretKey key) {
		writeBytes(key.getEncoded());
	}

	/**
	 * Writes an ArrayList of strings to the CSV data. Each element is encoded
	 * using Base64 and separated by commas.
	 *
	 * @param arr the ArrayList of strings to write
	 */
	public void writeArrayList(ArrayList<String> arr) {
		builder.append(";");
		boolean first = true;
		for (String value : arr) {
			if (first == false)
				builder.append(",");
			append(value);
			first = false;
		}
	}

	/**
	 * Writes a Map of strings and doubles to the CSV data. Each entry contains
	 * a Base64-encoded key and value separated by a colon, while entries are
	 * separated by commas.
	 *
	 * @param map the Map containing string keys and double values to write
	 */
	public void writeMapStringDouble(Map<String, Double> map) {
		builder.append(";");
		boolean first = true;
		for (Map.Entry<String, Double> entry : map.entrySet()) {
			if (first == false)
				builder.append(",");
			append(entry.getKey());
			builder.append(":");
			append(entry.getValue());
			first = false;
		}
	}

	/**
	 * Returns the constructed CSV data as a string.
	 *
	 * @return the CSV data built by this CSVWriter
	 */
	public String construct() {
		return builder.toString();
	}
}
