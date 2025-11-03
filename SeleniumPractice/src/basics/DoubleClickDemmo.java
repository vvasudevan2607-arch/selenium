package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class DoubleClickDemmo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://omayo.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement doubleClick = driver.findElement(By.xpath("//*[@id=\"HTML46\"]/div[1]/button"));
		Actions doubleClick1 = new Actions(driver);
		doubleClick1.doubleClick(doubleClick).perform();
		Alert alt = driver.switchTo().alert();
		alt.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
