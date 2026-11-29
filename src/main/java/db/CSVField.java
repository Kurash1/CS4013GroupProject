package db;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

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

	private String get(int index) {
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
			arr.add(decodeString(value));
		}

		return arr;
	}

	private String decodeString(String value) {
		return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
	}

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
