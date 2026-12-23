package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingId 
{
	public static void main(String[] args) throws InterruptedException 
	{
	//launch browser
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		//navigate to amazon
		driver.get("https://www.amazon.com/");
		//wait for 4s
		Thread.sleep(4000);
		//locate search textfield and type decorate ights
		WebElement searchTextfield=driver.findElement(By.id("twotabsearchtextbox"));
		searchTextfield.sendKeys("Decoration Lights");
		//locate the search icon clink it
		driver.findElement(By.id("nav-search-submit-button")).click();
		Thread.sleep(3000);
		driver.quit();
	}

}
