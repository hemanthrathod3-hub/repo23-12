package com.popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TaskHandlingPopup {
	public static void main(String[] args) throws InterruptedException {
		  WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.shoppersstack.com/products_page/69");
	        driver.findElement(By.id("compare")).click();
	        Thread.sleep(2000);
	        Set<String> allWinId = driver.getWindowHandles();
	        allWinId.remove(driver.getWindowHandle());
	        for (String childId : allWinId) {
		        driver.switchTo().window(childId);}
	        driver.close();
	}
}


	        