package org.test;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class4 {
public static void main(String[]args) {
	WebDriverManager.edgedriver().setup();
	WebDriver driver = new EdgeDriver();
	driver.get("https://demo.guru99.com/test/web-table-element.php");
	WebElement table = driver.findElement(By.tagName("table"));
	WebElement tbody = table.findElement(By.tagName("tbody"));
	List<WebElement>trows = tbody.findElements(By.tagName("tr"));
		for(int i=0;i<trows.size();i++) {
			WebElement row = trows.get(i);
	List<WebElement>tdata = row.findElements(By.tagName("td"));
		for(int j=0;j<tdata.size();j++) {
	WebElement td1 = tdata.get(j);
	String company = td1.getText();
	System.out.println(company);
	if(company.equals("Capital First")) {
	WebElement td = tdata.get(0);
		String text = td.getText(); 
		System.out.println(text);
		
	}
		}		
}
	}
}