package basics;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseProcess{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement rightClick = driver.findElement(By.xpath("/html/body/span"));
		Actions act = new Actions(driver);
		act.contextClick(rightClick).perform();
		WebElement doubleClick = driver.findElement(By.xpath("/html/body/button"));
		Actions act1 = new Actions(driver);
		act1.doubleClick(doubleClick).perform();
		Alert alt = driver.switchTo().alert();
		alt.accept();
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
