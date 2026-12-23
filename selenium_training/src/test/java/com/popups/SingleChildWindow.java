package com.popups;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SingleChildWindow {
	public static void main(String[] args) throws InterruptedException {
		   WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
	        driver.findElement(By.xpath("//h2[text()='Watches']/..//button")).click();
	        //switching the control to child window
	        //fetch the id of the window available
	        String parentWinId = driver.getWindowHandle();
	        Set<String> allWinId = driver.getWindowHandles();
	        allWinId.remove(parentWinId);
	        
	        for (String childId : allWinId) {driver.switchTo().window(childId);}
	        
	        driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
	        
	        Thread.sleep(2000);
	        driver.close();

}
}