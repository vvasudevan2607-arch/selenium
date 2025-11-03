package task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandleDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		List<WebElement> headingRow = driver.findElements(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/thead/tr"));
		for(int i=1;i<=headingRow.size();i++)
		{
			List<WebElement> headingColoumn = driver.findElements(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/thead/tr["+i+"]/th"));
			for(int j=1;j<=headingColoumn.size();j++)
			{
				String text = driver.findElement(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/thead/tr["+i+"]/th["+j+"]")).getText();
				System.out.print(text  +"  ");
			}
			System.out.println();
		
		}
		List<WebElement> tBodyRow = driver.findElements(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/tbody/tr"));
		for(int i=1;i<=tBodyRow.size();i++)
		{
			List<WebElement> tBodyColoumn = driver.findElements(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/tbody/tr["+i+"]/td"));
			for(int j=1;j<=tBodyColoumn.size();j++)
			{
				String text = driver.findElement(By.xpath("/html/body/div[3]/div[2]/fieldset[2]/div[1]/table/tbody/tr["+i+"]/td["+j+"]")).getText();
				System.out.print(text  +"  ");
			}
			System.out.println();
		}
	
	
	
	
	
	
	}

}
