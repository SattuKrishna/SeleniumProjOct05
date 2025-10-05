package mpack;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGAsserts {
	
	@BeforeClass
	public void setup()
	{
		System.out.println("This is before method");
	}
	@AfterClass
	public void setup1()
	{
		System.out.println("This is after method");
	}

	@Test
	public void testRegister()

	{
System.out.println("Registration test got executed");
		
	}

	@Test
	public void Login()
	{
		System.out.println("Login page");
	}
	@Test
	public void Homepage()
	{
		System.out.println("Home page");
	}
}
