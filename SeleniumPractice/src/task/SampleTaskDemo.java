package task;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SampleTaskDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--incognito","--start-maximized");
		WebDriver driver = new ChromeDriver(opt);
//    	driver.manage().window().maximize();
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	driver.get("https://www.saucedemo.com/");
    	System.out.println(driver.getCurrentUrl());
    	System.out.println(driver.getTitle());
    	WebElement name = driver.findElement(By.cssSelector("input#user-name"));
    	name.sendKeys("standard_user");
    	WebElement pass = driver.findElement(By.cssSelector("input#password"));
    	pass.sendKeys("secret_sauce");
    	WebElement login = driver.findElement(By.name("login-button"));
    	login.click();
//    	WebElement labsBackPack = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div/div/div/div[2]/div[2]/div[2]/button"));
//    	labsBackPack.click();
    	WebElement labsBackPack = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
    	labsBackPack.click();
    	WebElement labsBikeLight = driver.findElement(By.name("add-to-cart-sauce-labs-bike-light"));
    	labsBikeLight.click();
    	WebElement labsBoltShirt = driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt"));
    	labsBoltShirt.click();
    	WebElement labsFleeceJacket = driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket"));
    	labsFleeceJacket.click();
    	JavascriptExecutor js = (JavascriptExecutor)driver;
    	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
    	WebElement labsOnesie = driver.findElement(By.id("add-to-cart-sauce-labs-onesie"));
    	labsOnesie.click();
    	WebElement tShirtRed = driver.findElement(By.id("add-to-cart-test.allthethings()-t-shirt-(red)"));
	    tShirtRed.click();
	    WebElement addToCartButton = driver.findElement(By.className("shopping_cart_link"));
	    addToCartButton.click();
	    JavascriptExecutor jsdriver = (JavascriptExecutor)driver;
    	js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
    	WebElement checkOutButton = driver.findElement(By.name("checkout"));
    	checkOutButton.click();
    	WebElement firstName = driver.findElement(By.id("first-name"));
    	WebElement lastName = driver.findElement(By.name("lastName"));
    	WebElement pincode = driver.findElement(By.name("postalCode"));
	    firstName.sendKeys("vasu");
	    lastName.sendKeys("devan");
	    pincode.sendKeys("600052");
	    WebElement continueButton = driver.findElement(By.id("continue"));
	    continueButton.click();
	    List<WebElement> text1 = driver.findElements(By.className("cart_list"));
	    for(WebElement aa:text1)
	    {
	    	System.out.println(aa.getText());
	    }
	    List<WebElement> text2 = driver.findElements(By.className("summary_info"));
	    for(WebElement aa:text2)
	    {
	    	System.out.println(aa.getText());
	    }
	    WebElement finishButton = driver.findElement(By.name("finish"));
	    finishButton.click();
	}

}
