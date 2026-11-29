package db;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Map;

import javax.crypto.SecretKey;

public class CSVWriter {
	private StringBuilder builder;

	public CSVWriter() {
		builder = new StringBuilder();
	}

	private void append(String value) {
		builder.append(Base64.getEncoder().encodeToString(
				value.getBytes(StandardCharsets.UTF_8)));
	}

	private void write(String value) {
		builder.append(";");
		append(value);
	}

	public void writeBytes(byte[] value) {
		builder.append(";");
		builder.append(Base64.getEncoder().encodeToString(value));
	}

	public void startObject(String type) {
		builder.append(type);
	}

	public void endObject() {
		builder.append("\n");
	}

	public void writeInt(int value) {
		write(String.valueOf(value));
	}

	public void append(double value) {
		append(String.valueOf(value));
	}

	public void writeString(String value) {
		write(value);
	}

	public void writeKey(SecretKey key) {
		writeBytes(key.getEncoded());
	}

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

	public String construct() {
		return builder.toString();
	}
}
