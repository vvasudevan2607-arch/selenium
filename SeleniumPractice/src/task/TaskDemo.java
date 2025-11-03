package task;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class TaskDemo {


	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		ChromeOptions option = new ChromeOptions();
		option.addArguments("--incognito","--start-maximized");
		ChromeDriver driver = new ChromeDriver(option);
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement name = driver.findElement(By.cssSelector("input[id='name']"));
		name.sendKeys("Tester");
		WebElement eMail = driver.findElement(By.cssSelector("input[id='email']"));
		eMail.sendKeys("tester12345");
		WebElement phoneNumber = driver.findElement(By.cssSelector("input[id='phone']"));
		phoneNumber.sendKeys("1234567890");
		WebElement dynamicButton = driver.findElement(By.name("start"));
		dynamicButton.click();
		JavascriptExecutor jsDriver = (JavascriptExecutor)driver;
		jsDriver.executeScript("window.scrollBy(0,600)");
		WebElement male = driver.findElement(By.id("male"));
		male.click();
		WebElement checkBox = driver.findElement(By.xpath("//input[@id='friday']"));
		checkBox.click();
		WebElement country = driver.findElement(By.xpath("//select[@id='country']"));
		Select countryMenu = new Select(country);
		countryMenu.selectByValue("canada");
		WebElement colours = driver.findElement(By.id("colors"));
		Select coloursMenu = new Select(colours);
		coloursMenu.selectByIndex(01);
		WebElement animals = driver.findElement(By.id("animals"));
		Select animalsMenu = new Select(animals);
		animalsMenu.selectByIndex(03);
		WebElement alertButton = driver.findElement(By.id("alertBtn"));
		alertButton.click();
		Alert alt = driver.switchTo().alert();
		alt.accept();
		WebElement alertButton1 = driver.findElement(By.id("confirmBtn"));
		alertButton1.click();
		Alert alt1 = driver.switchTo().alert();
		alt1.dismiss();
		WebElement alertButton2 = driver.findElement(By.id("promptBtn"));
		alertButton2.click();
		Alert alt2 = driver.switchTo().alert();
		alt2.sendKeys("vasu");
		alt2.accept();
	    JavascriptExecutor jsDriver1 = (JavascriptExecutor)driver;
		jsDriver1.executeScript("window.scrollBy(0,600)");
		WebElement mouseHover = driver.findElement(By.className("dropbtn"));
		Actions act = new Actions(driver);
		act.click(mouseHover).perform();
		WebElement mobile = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div/div[6]/div[1]/div/div/a[1]"));
		act.click(mobile).perform();
		JavascriptExecutor jsDriver2 = (JavascriptExecutor)driver;
		jsDriver2.executeScript("window.scrollBy(0,1200)");
		WebElement doubleClick = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[3]/div/aside/div/div[7]/div[1]/button"));
		Actions act1 = new Actions(driver);
		act1.doubleClick(doubleClick).perform();
		WebElement dragFrom = driver.findElement(By.id("draggable"));
		WebElement dropTO = driver.findElement(By.id("droppable"));
		Actions act2 = new Actions(driver);
		act2.dragAndDrop(dragFrom, dropTO).perform();
		String file ="C:\\Users\\VASUDEVAN\\OneDrive\\Desktop";
		String fileNew = "C:\\Users\\VASUDEVAN\\OneDrive\\Desktop";
		TakesScreenshot ts = (TakesScreenshot)driver;
		File ssAs = ts.getScreenshotAs(OutputType.FILE);
		File ssTo = new File(fileNew+"//takess2.png");
		FileHandler.copy(ssAs, ssTo);
		JavascriptExecutor jsDriver3 = (JavascriptExecutor)driver;
		jsDriver.executeScript("window.scrollBy(0,1000)");
		List<WebElement> headingRow = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr"));
		for(int i=1;i<=headingRow.size();i++)
		{
			List<WebElement> headingColoumn = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr["+i+"]/th"));
			for(int j=1;j<=headingColoumn.size();j++)
			{
				 String text = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr["+i+"]/th["+j+"]")).getText();
				 System.out.print(text +"/     /");
			}
			System.out.println();
		}
		List<WebElement> tBodyRow = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr"));
		for(int i=1;i<=tBodyRow.size();i++)
		{
			List<WebElement> tBodyColoumn = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr["+i+"]/td"));
			for(int j=1;j<=tBodyColoumn.size();j++)
			{
				String text = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[3]/div[1]/table/tbody/tr["+i+"]/td["+j+"]")).getText();
				System.out.print(text +"/   /");
			}
			System.out.println();
		}
		System.out.println("________________________________________________________");
		List<WebElement> dynamicheadingRow = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/thead/tr"));
		for(int i=1;i<=dynamicheadingRow.size();i++)
		{
			List<WebElement> dynamicheadingColoumn = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/thead/tr["+i+"]/th"));
			for(int j=1;j<=dynamicheadingColoumn.size();j++)
			{
				 String text = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/thead/tr["+i+"]/th["+j+"]")).getText();
				 System.out.print(text +"/    /");
			}
			System.out.println();
		}
		List<WebElement> dynamictBodyRow = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/tbody/tr"));
		for(int i=1;i<=dynamictBodyRow.size();i++)
		{
			
			
			List<WebElement> dynamictBodyColoumn = driver.findElements(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/tbody/tr["+i+"]/td"));
			for(int j=1;j<=dynamictBodyColoumn.size();j++)
			{
				String text = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[4]/div[1]/table/tbody/tr["+i+"]/td["+j+"]")).getText();
				System.out.print(text +"/    /");
			}
			System.out.println();
		}
		WebElement checkBox1 = driver.findElement(By.xpath("/html/body/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div/div[4]/div[1]/div/div/div[5]/div[1]/div/table/tbody/tr[3]/td[4]/input"));
		checkBox1.click();
		System.out.println("====================================");
		List<WebElement> divTag = driver.findElements(By.tagName("div"));
		System.out.println("Number of div tag:"+divTag.size());
//		for(WebElement aa :divTag)
//		{
//			System.out.println(aa.getAttribute("divTag"));
//			System.out.println(aa.getText());
//		}
		List<WebElement> scriptTag = driver.findElements(By.tagName("script"));
		System.out.println("Number of script Tag:"+scriptTag.size());
		List<WebElement> buttonTag = driver.findElements(By.tagName("button"));
		System.out.println("Number of button Tag:"+buttonTag.size());
		List<WebElement> aTag = driver.findElements(By.tagName("a"));
		System.out.println("Number of a Tag:"+aTag.size());
		for(WebElement aa:aTag)
		{
			System.out.println(aa.getAttribute("href"));
			System.out.println(aa.getText());
		}

	
	
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
