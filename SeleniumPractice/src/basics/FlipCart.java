package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FlipCart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriver driver= new FirefoxDriver();
		 driver.get("https://www.facebook.com/");
		 driver.manage().window().maximize();
		 System.out.println(driver.getCurrentUrl());
		 System.out.println(driver.getTitle());
		 driver.findElement(By.linkText("Instagram")).click();
		 
		 
	}

}
