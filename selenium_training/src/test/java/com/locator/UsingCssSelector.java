package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelector 
{
	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
				//username
				driver.findElement(By.cssSelector("input[placeholder='Enter your name']")).sendKeys("Hemanth");
				//email
				driver.findElement(By.cssSelector("input[type='email']")).sendKeys("hemanthrathod3@gmail.com");
				//password
				driver.findElement(By.cssSelector("input[placeholder='Enter your password']")).sendKeys("@Hh0143H");
				//register
				driver.findElement(By.cssSelector("button[type='submit']")).click();
				Thread.sleep(2000);
				driver.quit();
				
	}
}
