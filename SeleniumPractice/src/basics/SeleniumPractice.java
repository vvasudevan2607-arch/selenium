package basics;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class SeleniumPractice {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement radioButton2 = driver.findElement(By.xpath("/html/body/div[1]/div[1]/fieldset/label[2]/input"));
		radioButton2.click();
		WebElement select = driver.findElement(By.id("dropdown-class-example"));
		Select selectMenu = new Select(select);
		selectMenu.selectByIndex(1);
		WebElement checkBox2 = driver.findElement(By.id("checkBoxOption2"));
		checkBox2.click();
		WebElement alertButton = driver.findElement(By.id("alertbtn"));
		alertButton.click();
		Thread.sleep(1000);
		Alert alt = driver.switchTo().alert();
		alt.accept();
		JavascriptExecutor jsdriver = (JavascriptExecutor)driver;
		jsdriver.executeScript("window.scrollBy(0,1000)");
		WebElement mouseHover = driver.findElement(By.id("mousehover"));
		Actions act = new Actions(driver);
		act.moveToElement(mouseHover).perform();
		act.contextClick(mouseHover).perform();
		WebElement frame = driver.findElement(By.id("courses-iframe"));
		driver.switchTo().frame(frame);
		WebElement register = driver.findElement(By.xpath("/html/body/div/header/div[2]/div/div/div[2]/div[1]/a"));
		register.click();
		driver.switchTo().defaultContent();
		driver.switchTo().newWindow(WindowType.TAB).navigate().to("https://demoqa.com/droppable/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement dragFrom = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/div/div[1]/div/div[1]"));
		WebElement dropTo = driver.findElement(By.xpath("/html/body/div[2]/div/div/div/div[2]/div[2]/div/div[1]/div/div[2]"));
		Actions act1 = new Actions(driver);
		act1.dragAndDrop(dragFrom, dropTo).perform();
		
	}

}
