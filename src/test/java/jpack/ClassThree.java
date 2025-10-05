package jpack;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class ClassThree {
	
	@BeforeSuite
public void methodkp()
{
	System.out.println("this is before suite method");
}
	@AfterSuite
	public void methodkuy()
	{
		System.out.println("this is after suite method");
	}
	
	@Test
	public void testthree()
	{
		System.out.println("testone of classthree is executed");
	}

}
