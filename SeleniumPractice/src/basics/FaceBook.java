package basics;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FaceBook {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito","--start-maximized");
		WebDriver driver = new ChromeDriver(opt);
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement createnew = driver.findElement(By.linkText("Create new account"));
		boolean displayed = createnew.isDisplayed();
		System.out.println(displayed);
		boolean enabled = createnew.isEnabled();
		System.out.println(enabled);
		createnew.click();
		WebElement custombutton = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[4]/span/span[3]/label/input"));
		boolean displayed1 = custombutton.isDisplayed();
		boolean enabled1 = custombutton.isEnabled();
		boolean selected = custombutton.isSelected();
		System.out.println(displayed1);
		System.out.println(enabled1);
		System.out.println(selected);
		if(selected!=true)
		{
			custombutton.click();
		}
	}

}
