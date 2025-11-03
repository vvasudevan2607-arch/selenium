package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RediffRadioButton {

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
		WebElement female = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[2]/input"));
		boolean displayed1 =female.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = female.isEnabled();
		System.out.println(enabled1);
		boolean selected = female.isSelected();
		System.out.println(selected);
		if(selected!=true)
		{
			female.click();
		}
		
		
		
		
		
		
		
		
		
	}

}
