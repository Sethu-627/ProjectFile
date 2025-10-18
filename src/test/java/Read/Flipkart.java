package Read;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart {
public static void main(String[]args) throws AWTException, InterruptedException{
	System.setProperty("webdriver.edgedriver","C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\target\\Newplan.xlsx");
	WebDriver driver = new EdgeDriver();
	String s = "https://www.facebook.com/login/";
	driver.navigate().to(s);
	
	WebElement user = driver.findElement(By.id("email"));
	Actions a = new Actions(driver);
	a.sendKeys(user,"selenium").perform();
	a.doubleClick(user).perform();
	a.contextClick(user).build().perform();
	
	Robot a1 = new Robot();
	a1.keyPress(KeyEvent.VK_DOWN);
	a1.keyRelease(KeyEvent.VK_DOWN);
	//a1.keyPress(KeyEvent.VK_DOWN);
	//a1.keyRelease(KeyEvent.VK_DOWN);
	a1.keyPress(KeyEvent.VK_ENTER);
	a1.keyRelease(KeyEvent.VK_ENTER);
	a1.keyPress(KeyEvent.VK_TAB);
	a1.keyRelease(KeyEvent.VK_TAB);
	a1.keyPress(KeyEvent.VK_CONTROL);
	a1.keyPress(KeyEvent.VK_V);
	a1.keyRelease(KeyEvent.VK_CONTROL);
	a1.keyRelease(KeyEvent.VK_V);

	WebElement login  = driver.findElement(By.xpath("//button[text()='Log in']"));
	a.click(login).perform();
	
}
}
