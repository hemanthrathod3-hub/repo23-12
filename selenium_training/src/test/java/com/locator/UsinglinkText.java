package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsinglinkText {
	public static void main(String[] args) throws InterruptedException {
		//launch browser
		WebDriver driver=new ChromeDriver();
		//amximize
		driver.manage().window().maximize();
		//navigate to Amazon
		driver.get("https://www.amazon.in/");
		Thread.sleep(4000);
		//fb link
		driver.findElement(By.linkText("Facebook")).click();
		Thread.sleep(4000);
		driver.quit();
	}

}
