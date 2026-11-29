package db;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

public class CSVField {
	private String[] fields;

	public CSVField(String[] fields) {
		this.fields = fields;
	}

	/** Checks whether an optional field exists. */
	public boolean hasField(int index) {
		return index >= 0 && index + 1 < fields.length;
	}

	public String getType() {
		return fields[0];
	}

	public String get(int index) {
		return fields[index + 1];
	}

	public int getInt(int index) {
		return Integer.parseInt(getString(index));
	}

	public String getString(int index) {
		return new String(getBytes(index), StandardCharsets.UTF_8);
	}

	public byte[] getBytes(int index) {
		return Base64.getDecoder().decode(get(index));
	}

	public SecretKey getKey(int index) {
		return new SecretKeySpec(getBytes(index), "AES");
	}

	public ArrayList<String> getArrayList(int index) {
		String field = fields[index + 1];
		String[] values = field.split(",");
		ArrayList<String> arr = new ArrayList<String>();

		for (String value : values) {
			arr.add(value);
		}

		return arr;
	}
}
