package jpack;



import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ClassOne {
	
	
	@Test
	public void testOneA() throws InterruptedException
	{
		System.out.println("testone of classoneA is executed");
		
		
	}
	
	@Test
	public void testOneB() throws Throwable
	{
		System.out.println("testone of classoneA is executed");

	}
	
	@Test
	public void testOneC() throws Throwable
	{
		System.out.println("testone of classoneA is executed")
	}
	
	@Test
	public void testOneD() throws Throwable
	{
		System.out.println("testone of classoneA is executed")
	}

}
