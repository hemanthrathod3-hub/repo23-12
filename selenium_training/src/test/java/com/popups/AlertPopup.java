package com.popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopup {
	public static void main(String[] args) throws InterruptedException {
		   WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.cssSelector("[value=\'Search\']")).click();
	        Thread.sleep(2000);
	        //handle the alert popup
	        
	        driver.switchTo().alert().accept();
	        //click on login
	        driver.findElement(By.linkText("log in")).click();
	}

}
