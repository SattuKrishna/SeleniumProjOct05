package mpack;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import Epack.ExtentSparkReporter;

public class Demo {
	
	
	
	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://in.bookmyshow.com/movies/bengaluru/they-call-him-og/buytickets/ET00369074/20250925");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(2000);
		/*driver.findElement(By.id("dummy")).sendKeys("be");
		Thread.sleep(2000);
		int i=0;
		while(i<1)
		{
			Thread.sleep(2000);
			driver.findElement(By.id("dummy")).sendKeys(Keys.DOWN);
			i++;
		}
		Thread.sleep(2000);
		driver.findElement(By.id("dummy")).sendKeys(Keys.ENTER);
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//div[@class='sc-133848s-2 sc-1t5vwh0-1 ccqrhI dnWEBR'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='sc-1vmod7e-2 ixpVNC'])[1]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='sc-1pptoq6-0 kjRpPM'])[1]")).click();
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("(//div[@class='sc-vhz3gb-3 dkAzgv'])[1]")).click();
		Thread.sleep(10000);
		*/
		
		 driver.findElement(By.xpath("(//img[@class='sc-eykeme-1 iVbwwW'])[2]")).click();
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//div[@class='sc-1sufx7s-2 gBkLGr'])[2]")).isSelected();
		Thread.sleep(2000);
		/*Select select=new Select(pricerange);
		Thread.sleep(2000);
		select.selectByIndex(2);*/
		
		/*int j=0;
		
		while(j<3)
		{
			//Thread.sleep(2000);
			driver.findElement(By.xpath("(//img[@class='sc-eykeme-1 iVbwwW'])[2]")).sendKeys(Keys.DOWN);
			j++;
		}
		
		/* if (!pricerange.isSelected()) {
			 Thread.sleep(2000);
			 pricerange.click();
	        }*/
		 
		// driver.quit();

	}

}
