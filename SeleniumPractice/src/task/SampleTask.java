package task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SampleTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://x.com/");
    	System.out.println(driver.getCurrentUrl());
    	System.out.println(driver.getTitle());
    	WebElement createNew = driver.findElement(By.xpath("//span[text()='Create account']"));
//    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//    	wait.until(ExpectedConditions.elementToBeClickable(createNew)).click();
       	createNew.click();
    	WebElement name = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[1]/label/div/div[2]/div/input"));
    	name.sendKeys("Tester");
    	WebElement email = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[2]/label/div/div[2]/div/input"));
    	email.sendKeys("tester123@gamil.com");
    	WebElement month = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[3]/div[3]/div/div[1]/select"));
    	Select monthMenu = new Select(month);
    	monthMenu.selectByIndex(06);
    	WebElement days = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[3]/div[3]/div/div[2]/select"));
    	Select daysMenu = new Select(days);
    	daysMenu.selectByIndex(26);
    	WebElement years = driver.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/div/div/div/div/div[2]/div[2]/div/div/div[2]/div[2]/div[1]/div/div[2]/div[3]/div[3]/div/div[3]/select"));
    	Select yearsMenu = new Select(years);
    	yearsMenu.selectByVisibleText("1999");
    	WebElement nextButton = driver.findElement(By.xpath("//span[text()='Next']"));
    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    	
    
    	
	
	
	
	
	}

}
