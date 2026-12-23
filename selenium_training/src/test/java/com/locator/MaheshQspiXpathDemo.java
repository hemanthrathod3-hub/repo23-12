package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MaheshQspiXpathDemo {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/login1.0?sublist=0&scenario=1");
		Thread.sleep(4000);
		driver.findElement(By.cssSelector("input[placeholder='Username:']")).sendKeys("Hemanth");
		//password
		driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("@h0143");
		//register
		
		driver.findElement(By.cssSelector("input[type='checkbox']")).click();
		Thread.sleep(2000);
		driver.quit();
	}

}
