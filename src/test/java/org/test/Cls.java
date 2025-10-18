package org.test;


import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Cls {
	public static void main(String[]args) throws InterruptedException, IOException {
	WebDriverManager.edgedriver().setup();
	WebDriver driver = new EdgeDriver();
	String url = "https://www.naukri.com/registration/createAccount?othersrcp=22636";
	driver.navigate().to(url);
	WebElement el = driver.findElement(By.xpath("(//div[@class=\"radioWrap\"]//following::h2[contains(text(),'I')])[1]"));
	el.click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("//button[text()='Upload Resume']")).click();
	Thread.sleep(2000);
	Runtime.getRuntime().exec("C:\\Users\\bhara\\Documents");
	}
	
}
