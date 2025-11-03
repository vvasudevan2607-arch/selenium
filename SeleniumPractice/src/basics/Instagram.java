package basics;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Instagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--Incognito","--start-maximized");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.instagram.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement username = driver.findElement(By.name("username"));
		boolean displayed = username.isDisplayed();
		System.out.println(displayed);
		boolean enabled = username.isEnabled();
		System.out.println(enabled);
		username.sendKeys("Vasudevan");
		WebElement pass = driver.findElement(By.name("password"));
		boolean displayed1 = pass.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = pass.isEnabled();
		System.out.println(enabled1);
		pass.sendKeys("vasudev1234");
		WebElement login = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div/div/section/main/article/div[2]/div/div[2]/div/form/div/div[3]/button/div"));
		boolean displayed2 = login.isDisplayed();
		System.out.println(displayed2);
		boolean enabled2 = login.isEnabled();
		System.out.println(enabled2);
		login.click();
	
		
	}

}
