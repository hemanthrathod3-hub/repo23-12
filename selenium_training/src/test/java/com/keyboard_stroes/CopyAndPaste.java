package com.keyboard_stroes;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyAndPaste {
private static WebElement usernameTF;

public static void main(String[] args) throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	//Step2: Navigate to google
	driver.get("https://www.saucedemo.com/");
	Thread.sleep(2000);
	WebElement usernameTF = driver.findElement(By.id("user-name"));
	usernameTF.sendKeys("standard_user",Keys.CONTROL+"a");
	Thread.sleep(2000);
	usernameTF.sendKeys("standard_user",Keys.CONTROL+"c");
	Thread.sleep(2000);
	usernameTF.sendKeys(Keys.TAB,Keys.CONTROL+"v");
}
}

