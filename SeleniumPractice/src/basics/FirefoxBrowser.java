package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FirefoxOptions opt = new FirefoxOptions();
		opt.addArguments("--incognito");
		WebDriver driver = new FirefoxDriver(opt);
		driver.manage().window().maximize();
		driver.get("https://www.rediff.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		driver.findElement(By.linkText("Rediffmail")).click();
		driver.findElement(By.name("login")).sendKeys("vasu@rediffmail.com");
		driver.findElement(By.id("password")).sendKeys("Vasudev123");
		driver.findElement(By.name("proceed")).click();
		
	}

}
