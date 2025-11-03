package task;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://money.rediff.com/sectors");
		System.out.println(driver.getCurrentUrl());
		System.out.println(driver.getTitle());
		List<WebElement> headingRow = driver.findElements(By.xpath("/html/body/div[6]/div[1]/table/thead/tr"));
		int headingRowSize = headingRow.size();
		System.out.println(headingRowSize);
		for(int i=1;i<=headingRowSize;i++)
		{
			List<WebElement> headingColoumn = driver.findElements(By.xpath("/html/body/div[6]/div[1]/table/thead/tr["+i+"]/th"));
			int headingColomnSize = headingColoumn.size();
			System.out.println(headingColomnSize);
			for(int j=1;j<=headingColomnSize;j++)
			{
				 String text = driver.findElement(By.xpath("/html/body/div[6]/div[1]/table/thead/tr["+i+"]/th["+j+"]")).getText();
				System.out.print(text  +  "   " );
			}
			System.out.println();
		}
			List<WebElement> tBodyRow = driver.findElements(By.xpath("/html/body/div[6]/div[1]/table/tbody/tr"));
		    for(int i=1;i<=tBodyRow.size();i++)
		    {
		    	List<WebElement> tBodyColoumn = driver.findElements(By.xpath("/html/body/div[6]/div[1]/table/tbody/tr["+i+"]/td"));
		    	for(int j=1;j<=tBodyColoumn.size();j++)
		    	{
		    		String text = driver.findElement(By.xpath("/html/body/div[6]/div[1]/table/tbody/tr["+i+"]/td["+j+"]")).getText();
		    		System.out.print(text  +  "   ");
		    	}
		    	System.out.println();
		    }
			
			
			
			
			
		}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}



