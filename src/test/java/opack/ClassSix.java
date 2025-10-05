package opack;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ClassSix {

	public static void main(String[] args) throws IOException {
		// Load properties from file
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("data.properties");
		prop.load(fis);

		// Print properties
		System.out.println(prop.getProperty("url"));
		System.out.println(prop.getProperty("email"));
		System.out.println(prop.getProperty("password"));

		// Set new property and save
		prop.setProperty("result", "pass");
		FileOutputStream fos = new FileOutputStream("data.properties");
		prop.store(fos, null);

		// Close streams
		fis.close();
		fos.close();
	}
}
