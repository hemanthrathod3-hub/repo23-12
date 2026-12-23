package com.popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleTabs {
	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Facebook")).click();
	        driver.findElement(By.linkText("Twitter")).click();
	        driver.findElement(By.linkText("YouTube")).click();
	        Set<String> allWinId = driver.getWindowHandles();
	        Thread.sleep(2000);
	        for (String winId : allWinId) {
		        driver.switchTo().window(winId);
	        Thread.sleep(2000);
	        if (driver.getTitle().contains("NopCommerce | Facebook"))
	        {
	       
	        	break;
	        	}
	        }
	    	driver.close();
	       
	}
}

	      
		


	


