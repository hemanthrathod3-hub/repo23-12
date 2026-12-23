package com.webdriver_methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Test2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);	
		//click fb link
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(2000);
		String parentId=driver.getWindowHandle();
		Set<String> allWinIds=driver.getWindowHandles();	
		allWinIds.remove(parentId);
		for (String childId : allWinIds) {
			driver.switchTo().window(childId);
			}
		Thread.sleep(2000);
		//close
		driver.close();
	}

}
