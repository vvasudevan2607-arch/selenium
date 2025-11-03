package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		WebElement creatnew = driver.findElement(By.linkText("Create new account"));
		boolean displayed = creatnew.isDisplayed();
		System.out.println(displayed);
		boolean enabled = creatnew.isEnabled();
		System.out.println(enabled);
		creatnew.click();
		WebElement malebutton = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div[2]/div/div/div/form/div/div[4]/span/span[2]/label/input"));
		boolean displayed1 = malebutton.isDisplayed();
		System.out.println(displayed1);
		boolean enabled1 = malebutton.isEnabled();
		System.out.println(enabled1);
		boolean selected = malebutton.isSelected();
		System.out.println(selected);
		if(selected!=true)
		{
			malebutton.click();
		}
	}

}
