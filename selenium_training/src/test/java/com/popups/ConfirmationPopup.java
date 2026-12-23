package com.popups;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ConfirmationPopup {
	public static void main(String[] args) throws InterruptedException {
		   WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoapps.qspiders.com/ui/alert?sublist=0");
	        
	        driver.findElement(By.xpath("//td[text()='Levis Shirt']/..//input")).click();
	        
	        driver.findElement(By.id("deleteButton")).click();
	        Thread.sleep(2000);
	        //handle the alert popup
	        
	        driver.switchTo().alert().dismiss();
	        driver.findElement(By.id("deleteButton")).click();
	        Thread.sleep(2000);
	        driver.switchTo().alert().accept();
	       
	}
}
