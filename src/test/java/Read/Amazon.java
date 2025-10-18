package Read;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class Amazon {
public static void main (String[]args) { //throws InterruptedException 
	System.setProperty("webdriver.edgedriver","C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\target\\Newplan.xlsx");
	WebDriver driver = new EdgeDriver();
    String url = "https://en-gb.facebook.com/";
    driver.navigate().to(url);
    driver.manage().window().maximize();

    WebElement user  = driver.findElement(By.xpath("//input[contains(@placeholder,'Ema')]"));
		user.sendKeys("987654");	
		String attribute = user.getAttribute("value");
		System.out.println(attribute);
		

     WebElement pass = driver.findElement(By.name("pass"));
     pass.sendKeys("2223456778");



     WebElement log = driver.findElement(By.partialLinkText("Log in"));
     log.click();


}
}


