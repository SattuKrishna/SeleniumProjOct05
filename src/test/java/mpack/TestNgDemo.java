package mpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.SkipException;
import org.testng.annotations.Test;


public class TestNgDemo {
	
	
	@Test
	public  void sampleautomationtest() {
		// TODO Auto-generated method stub

	
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("alert1")).click();
	}
	
	@Test
	public void failedtestcase()
	{
		int a=10;
		System.out.println(a/0);
	}
	@Test
	public void skippedtestcase() throws Throwable
	{
		int age=10;
		if(age<18)
		{
			throw new SkipException("Age cannot be lessthan 18---hence skipping this testcase");
		}
		
	}

	
}
