package ppack;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class ClassTen {
	
	
	@Test
	public void testtenA()
	{
		int a=1,b=5,c=9;
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		if(a==1)
		{
			Assert.assertTrue(b<c);
		}
		else if(a==2)
		{
			
			Assert.assertTrue(b>c);
		}
		else if(a==3)
		{
			throw new SkipException("Test Skipped");
		}
		
		driver.close();
		
		
	}
	public void testtenB()
	{
		int a=2,b=5,c=9;
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		if(a==1)
		{
			Assert.assertTrue(b<c);
		}
		else if(a==2)
		{
			
			Assert.assertTrue(b>c);
		}
		else if(a==3)
		{
			throw new SkipException("Test Skipped");
		}
		
		driver.close();
		
		
	}
	public void testtenC()
	{
		int a=3,b=5,c=9;
		WebDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		if(a==1)
		{
			Assert.assertTrue(b<c);
		}
		else if(a==2)
		{
			
			Assert.assertTrue(b>c);
		}
		else if(a==3)
		{
			throw new SkipException("Test Skipped");
		}
		
		driver.close();
		
		
	}

}
