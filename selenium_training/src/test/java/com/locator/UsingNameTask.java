package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingNameTask {
	public static void main(String[] args) throws InterruptedException {
		//launch browser
				WebDriver driver=new ChromeDriver();
				//maximize
				driver.manage().window().maximize();
				//navigate to ebay.com
				driver.get("https://demoapps.qspiders.com/ui?scenario=1");
				//wait 3s
				Thread.sleep(3000);
				driver.findElement(By.name("name")).sendKeys("Hemanth");
				driver.findElement(By.name("email")).sendKeys("hemanthrathod@gmail.com");
				driver.findElement(By.name("password")).sendKeys("12345678");
				Thread.sleep(3000);
				driver.quit();
	}

}
