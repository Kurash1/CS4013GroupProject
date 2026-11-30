package db;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

import uni.Department;
import uni.Module;
import uni.Programme;
import uni.Semester;
import uni.Student;
import user.AdminUser;
import user.FacultyUser;
import user.StudentUser;

/**
 * A class that contains the serialize and deserialize static methods.
 *
 * @author Jesse Ranta
 */
public class CSVDatabase {
	/**
	 * Serializes all in-memory data and writes it to the db.csv file.
	 * The data from the user and university classes is written using a CSVWriter.
	 *
	 * @throws Exception if writing the database file fails
	 */
	public static void serialize() throws Exception {
		FileWriter csv = new FileWriter("db.csv");
		CSVWriter writer = new CSVWriter();

		AdminUser.serialize(writer);
		FacultyUser.serialize(writer);
		StudentUser.serialize(writer);

		Department.serialize(writer);
		Module.serialize(writer);
		Programme.serialize(writer);
		Student.serialize(writer);
		Semester.serialize(writer);

		csv.write(writer.construct());
		csv.close();
	}

	/**
	 * Deserializes the db.csv file row by row and loads the stored data
	 * into memory using the corresponding classes.
	 *
	 * @throws Exception if reading the database file or deserializing its data fails
	 */
	public static void deserialize() throws Exception {
		File csv = new File("db.csv");
		Scanner reader = new Scanner(csv);
		while (reader.hasNextLine()) {
			String data = reader.nextLine();
			CSVField field = new CSVField(data.split(";", -1));

			AdminUser.deserialize(field);
			FacultyUser.deserialize(field);
			StudentUser.deserialize(field);

			Department.deserialize(field);
			Module.deserialize(field);
			Programme.deserialize(field);
			Student.deserialize(field);
			Semester.deserialize(field);
		}
		reader.close();
	}

}
