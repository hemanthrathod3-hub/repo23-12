package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathBySurrounding {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/Lenovo/OneDrive/Desktop/Xpathbysurroding.html");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//label[text()='B:']/..//input")).click();
	
		
	}
	

}
