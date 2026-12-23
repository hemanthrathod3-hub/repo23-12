package com.relative_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class ToRightOf {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(4000);
		//write the username
		WebElement usernameTextfield = driver.findElement(By.cssSelector("[placeholder='Username:']"));
		 usernameTextfield.sendKeys("Hemanth");
		 //write the password
		 driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(usernameTextfield)).sendKeys("pass");
		
	}

}
