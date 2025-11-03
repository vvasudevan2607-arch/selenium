package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumPractice1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement name = driver.findElement(By.id("name"));
		name.sendKeys("Vasudevan");
		WebElement emailId = driver.findElement(By.id("email"));
		emailId.sendKeys("Tester123@gamil.com");
		WebElement mobileNumber = driver.findElement(By.id("phone"));
		mobileNumber.sendKeys("1234567890");
		JavascriptExecutor jsDriver = (JavascriptExecutor)driver;
		jsDriver.executeScript("window.scrollBy(0,500)");
		WebElement radioButton = driver.findElement(By.id("female"));
		radioButton.click();
		WebElement checkBox = driver.findElement(By.id("tuesday"));
		checkBox.click();
		WebElement alert = driver.findElement(By.id("alertBtn"));
		alert.click();
		Alert alt = driver.switchTo().alert();
		alt.accept();
		WebElement alert1 = driver.findElement(By.id("confirmBtn"));
		alert1.click();
		Thread.sleep(1000);
		Alert alt1 = driver.switchTo().alert();
		alt1.dismiss();
		WebElement alert2 = driver.findElement(By.id("promptBtn"));
		alert2.click();
		Thread.sleep(1000);
		Alert alt2 = driver.switchTo().alert();
		alt2.sendKeys("vasu");
		alt2.accept();
		WebElement country = driver.findElement(By.id("country"));
		Select countryMenu = new Select(country);
		countryMenu.selectByValue("india");
		WebElement mouseHover = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div/div[6]/div[1]/div/button"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseHover).perform();
		WebElement mouseHoverMenu = driver.findElement(By.linkText("Mobiles"));
		act.click(mouseHoverMenu).perform();
		JavascriptExecutor jsDriver1 = (JavascriptExecutor)driver;
		jsDriver1.executeScript("window.scrollBy(0,1300)");
		WebElement doubleClick = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div/div[7]/div[1]/button"));
		Actions act1 = new Actions(driver);
		act1.doubleClick(doubleClick).perform();
		WebElement dragFrom = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div/div[8]/div[1]/div[1]/p"));
		WebElement dropTo = driver.findElement(By.id("droppable"));
		Actions act2 = new Actions(driver);
		act2.dragAndDrop(dragFrom, dropTo).perform();
			
	}

}
