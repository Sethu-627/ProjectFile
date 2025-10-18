package Automate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Facebook {
public static void main(String[]args) {
	System.setProperty("webdriver.edge.driver","C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\target\\Newplan.xlsx");
	WebDriver driver = new EdgeDriver();
	String s = "https://www.facebook.com/login/";
	driver.navigate().to(s);
	
	WebElement user = driver.findElement(By.xpath("//span[text()='Login']"));
	Actions a = new Actions(driver);
	a.sendKeys(user,"selenium").perform();
	a.doubleClick(user).perform();
	a.contextClick(user).build().perform();
	
	}
}
