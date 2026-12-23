package com.popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleChildFaceboo {
	public static void main(String[] args) throws InterruptedException {
		   WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demowebshop.tricentis.com/");
	        driver.findElement(By.linkText("Facebook")).click();
	        
	        String parentWinId = driver.getWindowHandle();
	        Set<String> allWinId = driver.getWindowHandles();
	        allWinId.remove(parentWinId);
	        
	        for (String childId : allWinId) {
	        driver.switchTo().window(childId);}
	        
	        Thread.sleep(2000);
	        driver.close();


}
}
