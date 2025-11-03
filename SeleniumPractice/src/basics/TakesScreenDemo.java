package basics;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class TakesScreenDemo {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String fold = "C:\\Users\\VASUDEVAN\\OneDrive\\Desktop\\take ss";
		String fnew = "C:\\Users\\VASUDEVAN\\OneDrive\\Desktop\\take ss";
		System.out.println((fold.length())+""+(fnew.length()));
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		TakesScreenshot ts = (TakesScreenshot)driver;
		File ssAs = ts.getScreenshotAs(OutputType.FILE);
		File ssTo = new File(fold+"//takess.png");
		FileHandler.copy(ssAs, ssTo);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
