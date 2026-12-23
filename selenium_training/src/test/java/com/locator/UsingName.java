package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingName {
	public static void main(String[] args) throws InterruptedException {
		//launch browser
		WebDriver driver=new ChromeDriver();
		//maximize
		driver.manage().window().maximize();
		//navigate to ebay.com
		driver.get("https://www.ebay.com/");
		//wait 3s
		Thread.sleep(3000);
		//type dresses in the search text field
		driver.findElement(By.name("_nkw")).sendKeys("Dresses");
		//click search button
		driver.findElement(By.id("gh-search-btn")).click();
		Thread.sleep(3000);
		driver.quit();
		
	}

}
