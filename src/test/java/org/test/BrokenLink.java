package org.test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import javax.net.ssl.HttpsURLConnection;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class BrokenLink {
public static BrokenLink b = null;
	private BrokenLink() {	
}
public static BrokenLink method() {
	if(b == null) {
		b = new BrokenLink();
	}
	return b;
	
	
}
	
	public void brokenLinks() {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\src\\main\\resources\\Driver\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	List<WebElement> links = driver.findElements(By.tagName("link"));
	Iterator<WebElement> it = links.iterator();
	while(it.hasNext()) {
		WebElement next = it.next();
		String href = next.getAttribute("href");
		if(href.isEmpty()||href==null) {
			System.out.println("Given link is empty or null");
			}
//		else if(href.startsWith("https://www.flipkart.com")) {
//			System.out.println("Link is not related to our application:"+href);
//		}
		else {
			try {
				HttpURLConnection http = (HttpURLConnection)(new URL(href).openConnection());
				http.setRequestMethod("HEAD");
				http.connect();
				int responseCode = http.getResponseCode();
				if(responseCode == 200) {
					System.out.println("Given link is not a broken link:"+href);
				}else {
					System.out.println("Given link is a broken link:"+href);
				}
			} catch (MalformedURLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}	
		}
	}	
}
public static void main(String[] args) {
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\bhara\\eclipse-workspace\\ProjectFile\\src\\main\\resources\\Driver\\chromedriver.exe");
	ChromeOptions options = new ChromeOptions();
	options.addArguments("start-maximized");
//	options.addArguments("--headless");
	options.addArguments("disable-notifications");
	options.addArguments("disable-popups");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://www.google.com/maps");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.findElement(By.xpath("//input[@id='searchboxinput']")).sendKeys("Guduvanchery");
	driver.findElement(By.xpath("//div[@data-suggestion-index='0']")).click();
	driver.findElement(By.xpath("//div[text()='Directions']")).click();
	driver.findElement(By.xpath("//span[text()='Your location']")).click();
	
	
	
	//	BrokenLink d = method();
//	BrokenLink e =method();
//	System.out.println(System.identityHashCode(d));  
//	System.out.println(System.identityHashCode(e));
//		brokenLinks();
	
	
	
}

}
