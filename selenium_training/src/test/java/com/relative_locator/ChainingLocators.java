package com.relative_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChainingLocators {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(4000);
		//write the username
		WebElement usernameTextfield = driver.findElement(By.cssSelector("[placeholder='Username:']"));
		 usernameTextfield.sendKeys("Hemanth");
		 WebElement passwordusernameTextfield=driver.findElement(By.cssSelector("[placeholder='password:']"));
}
}