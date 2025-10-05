package ppack;

import java.io.File;


import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.google.common.io.Files;

public class Listeners implements ITestListener {
	
	public void onTestStart(ITestResult result)
	{
		System.out.println("Test execution has started for test "+result.getName());
		
	}
	public void onTestSuccess(ITestResult result)
	{
		System.out.println("Test execution successfull test"+result.getName());
	}
	public void onTestFailure(ITestResult result)
	{
		
		WebDriver driver=new ChromeDriver();
		File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(file, new File("Screenshots\\screenshot3.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Test execution Failed test"+result.getName());
	}
	
	public void onTestSkipped(ITestResult result)
	{
		System.out.println("Test execution has Skipped");
	}
	
	public void onTestFinish(ITestContext context)
	{
		System.out.println("Test execution has finished test "+context.getName());
	}

}
