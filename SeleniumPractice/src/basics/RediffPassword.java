package basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffPassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mail.rediff.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement creatnew = driver.findElement(By.linkText("Create Account"));
		boolean displayed = creatnew.isDisplayed();
		System.out.println(displayed);
		boolean enabled = creatnew.isEnabled();
		System.out.println(enabled);
		creatnew.click();
		WebElement pass = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[6]/div/input"));
		boolean displayed1 = pass.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1=pass.isEnabled();
		System.out.println(enabled1);
		pass.sendKeys("IPHONE123");
		WebElement retypepass = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[7]/div/input"));
		boolean displayed2 = retypepass.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = retypepass.isEnabled();
		System.out.println(enabled2);
		retypepass.sendKeys("IPHONE123");
		List<WebElement> atag = driver.findElements(By.tagName("a"));
		System.out.println("Number of a tag in rediff"+  atag.size());
		for(WebElement aa:atag)
		{
			System.out.println(aa.getAttribute("href"));
			System.out.println(aa.getText());
		}
		List<WebElement> divtag = driver.findElements(By.tagName("div"));
		System.out.println("Number of div tag in rediff"+  divtag.size());
		List<WebElement> scriptTag = driver.findElements(By.tagName("Scripttag"));
		System.out.println("Number of script tag in reidff"  +scriptTag.size());
		List<WebElement> buttonTag = driver.findElements(By.tagName("ButtonTag"));
		System.out.println("Number of buttontag in rediff"  +buttonTag.size());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
