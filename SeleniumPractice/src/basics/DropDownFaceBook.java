											package basics;
											
											import java.util.List;
											
											import org.openqa.selenium.By;
											import org.openqa.selenium.WebDriver;
											import org.openqa.selenium.WebElement;
											import org.openqa.selenium.firefox.FirefoxDriver;
											import org.openqa.selenium.support.ui.Select;
											
											public class DropDownFaceBook {
											
												public static void main(String[] args) {
													// TODO Auto-generated method stub
													WebDriver driver = new FirefoxDriver();
													driver.manage().window().maximize();
													driver.get("https://www.facebook.com/");
													System.out.println(driver.getCurrentUrl());
													System.out.println(driver.getTitle());
													WebElement createNew = driver.findElement(By.linkText("Create new account"));
													createNew.click();
													WebElement days = driver.findElement(By.name("birthday_day"));
													Select dayMenu = new Select(days);
													dayMenu.selectByIndex(25);
													List<WebElement> dayopt = dayMenu.getOptions();
													for(WebElement aa:dayopt)
													{
														System.out.println(aa.getText());
													}
													WebElement month = driver.findElement(By.id("month"));
													Select monthMenu = new Select(month);
													monthMenu.selectByValue("6");
													List<WebElement> monthopt = monthMenu.getOptions();
													for(WebElement aa:monthopt)
													{
														System.out.println(aa.getText());
													}
													WebElement year = driver.findElement(By.id("year"));
													Select yearMenu = new Select(year);
													yearMenu.selectByVisibleText("1999");
													List<WebElement> menuOpt = yearMenu.getOptions();
													for(WebElement aa:menuOpt)
													{
														System.out.println(aa.getText());
													}
												}
											
											}
