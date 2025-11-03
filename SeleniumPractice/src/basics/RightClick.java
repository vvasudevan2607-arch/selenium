package basics;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/#top");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		List<WebElement> atag = driver.findElements(By.tagName("a"));
		System.out.println("Number of a tag in rahulshetty"+  atag.size());
		for(WebElement aa:atag)
		{
			System.out.println(aa.getAttribute("href"));
			System.out.println(aa.getText());
		}
		List<WebElement> divtag = driver.findElements(By.tagName("div"));
		System.out.println("Number of div tag in rahulshetty"+  divtag.size());
		WebElement right = driver.findElement(By.id("mousehover"));
		 Actions act = new Actions(driver);
		 act.contextClick(right).perform();
		 WebElement alert = driver.findElement(By.id("alertbtn"));
		 alert.click();
		 Thread.sleep(1000);
		 Alert alert1 = driver.switchTo().alert();
		 alert1.accept();
																
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
