package basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenDemo2 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
//		String file = "‪C:\\Users\\VASUDEVAN\\OneDrive\\Desktop\\take ss";
	    String fileNew = "C:\\Users\\VASUDEVAN\\OneDrive\\Desktop\\take ss";
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://testautomationpractice.blogspot.com/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		TakesScreenshot ts = (TakesScreenshot)driver;
		File ssAs = ts.getScreenshotAs(OutputType.FILE);
		File ssTo = new File(fileNew+"\\takess1.png");
		FileHandler.copy(ssAs, ssTo);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
