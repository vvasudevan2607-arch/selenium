package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDropDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement frame = driver.findElement(By.xpath("/html/body/div/div/div[2]/div/div/div[2]/div/div/div/p/iframe"));
		driver.switchTo().frame(frame);
		WebElement dragFrom = driver.findElement(By.xpath("//*[@id=\"gallery\"]/li[4]/img"));
		WebElement dropTo = driver.findElement(By.xpath("//*[@id=\"trash\"]"));
		Actions act = new Actions(driver);
		act.dragAndDrop(dragFrom, dropTo).perform();
		driver.switchTo().defaultContent();
		
		
		
		
		
		
		
		
	}

}
