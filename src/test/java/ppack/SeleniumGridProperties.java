package ppack;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
//import java.io.FileNotFoundException;
import java.util.Properties;

public class SeleniumGridProperties {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream("data.properties");
		prop.load(fis);
System.out.println(prop.getProperty("url"));
System.out.println(prop.getProperty("email"));
System.out.println(prop.getProperty("password"));
prop.setProperty("result", "pass");
FileOutputStream fos=new FileOutputStream("data.properties");
prop.store(fos, null);

	}

}
