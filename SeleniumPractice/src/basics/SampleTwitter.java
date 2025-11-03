package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SampleTwitter {

	public static void main(String[] args) throws InterruptedException{
		// TODO Auto-generated method stub
		
        	ChromeDriver driver = new ChromeDriver();
        	driver.manage().window().maximize();
        	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        	driver.get("https://x.com/");
        	System.out.println(driver.getCurrentUrl());
        	System.out.println(driver.getTitle());
        	WebElement createNew = driver.findElement(By.xpath("//span[text()='Create account']"));
        	createNew.click();
        	WebElement name = driver.findElement(By.xpath("//input[@autocapitalize='sentences']"));
        	name.sendKeys("Tester");
        	WebElement email = driver.findElement(By.cssSelector("input[autocomplete='email']"));
        	email.sendKeys("tester123@gamil.com");
        	Thread.sleep(1000);
        	WebElement month = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/main/div/div/div/div[2]/div[2]/div[1]/div/div/div[2]/div[3]/div[3]/div/div[1]/select"));
        	Select monthMenu = new Select(month);
        	monthMenu.selectByVisibleText("june");       	
//        	WebElement days = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/main/div/div/div/div[2]/div[2]/div/div/div/div[2]/div[3]/div[3]/div/div[2]/select"));
//     	    Select daysMenu = new Select(days);
//      	daysMenu.selectByIndex(26);
      	    
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
