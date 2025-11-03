package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffRecoveryEmail {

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
		WebElement recoverymail = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[14]/div/div/input"));
//		boolean displayed1 =recoverymail.isDisplayed();
//		System.out.println(displayed1);
//		boolean enabled1 = recoverymail.isEnabled();
//		System.out.println(enabled1);
		recoverymail.sendKeys("tester2607@gmail.com");
		WebElement tickbutton = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[15]/div/input"));
		boolean displayed2 =tickbutton.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = tickbutton.isEnabled();
		System.out.println(enabled2);
		boolean seleted = tickbutton.isSelected();
		System.out.println(seleted);
		if(seleted!=true)
		{
			tickbutton.click();
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
