package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Filpkart {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		driver.findElement(By.linkText("Minutes")).click();
		Thread.sleep(2000);
		driver.findElement(By.id("container")).click();
		driver.navigate().back();
		//driver.findElement(By.xpath("//span[contains(text(),'✕')]")).click();
	//	Thread.sleep(3000);
		WebElement element = driver.findElement(By.linkText("Mobiles & Tablets"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",element);
		driver.quit();

	}

}
