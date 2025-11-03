package basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AlertHandling {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement alertDemo = driver.findElement(By.id("alert1"));
		alertDemo.click();
		Thread.sleep(1000);
		Alert alt = driver.switchTo().alert();
		alt.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
