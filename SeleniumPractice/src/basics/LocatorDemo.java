package basics;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class LocatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		List<WebElement> divtag = driver.findElements(By.tagName("div"));
		System.out.println("Number of divtag in instagram: "+divtag.size());
		List<WebElement> buttontag = driver.findElements(By.tagName("button tag"));
		System.out.println("Number of buttontag in instagram:  "+buttontag.size());
		List<WebElement> scripttag = driver.findElements(By.tagName("script tag"));
		System.out.println("Number of scripttag in instagram:  "+scripttag.size());
		List<WebElement> atag = driver.findElements(By.tagName("a"));
		System.out.println("Number of a tag in instagram:  "+atag.size());
		for(WebElement aa:atag)
		{
			System.out.println(aa.getAttribute("href"));
			System.out.println(aa.getText());
		}
	}

}
