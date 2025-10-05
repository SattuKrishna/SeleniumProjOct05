package mpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Maven_e2e {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		WebElement accountlogin = driver.findElement(By.xpath("(//a[@class='dropdown-toggle'])[1]"));
		accountlogin.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Login']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("krishnakrish123@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();
		Thread.sleep(2000);

		System.out
				.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='Account']")).isDisplayed());
		// driver.quit();

		driver.findElement(By.xpath("//input[@class='form-control input-lg']")).sendKeys("Iphone");
		driver.findElement(By.xpath("//button[@class='btn btn-default btn-lg']")).click();
		System.out
				.println(driver.findElement(By.xpath("//*[@class='product-thumb']//a[text()='iPhone']")).isDisplayed());
		driver.findElement(By.xpath("//div[@class='caption']//a")).click();
		System.out.println(driver.findElement(By.xpath("//ul[@class='breadcrumb']//a[text()='iPhone']")).isDisplayed());
		driver.findElement(By.xpath("//input[@id='input-quantity']")).clear();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='input-quantity']")).sendKeys("2");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@class='btn btn-primary btn-lg btn-block']")).click();
		Thread.sleep(2000);

		System.out.println(driver.findElement(By.cssSelector("div[class*=\"alert-success\"]")).getText()
				.contains("Success: You have added iPhone to your shopping cart!"));

		driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']//a[text()='shopping cart']"))
				.click();
		driver.findElement(By.xpath("//a[text()='Checkout']")).click();

	}

}
