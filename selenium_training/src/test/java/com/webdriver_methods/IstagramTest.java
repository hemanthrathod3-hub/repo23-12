package com.webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IstagramTest {
	public static void main(String[] args)
	{
		//navigate to instagram
		WebDriver driver = new ChromeDriver();
		driver.manage().window().fullscreen();
		//fetch the dimension and print it
		Dimension dimension = driver.manage().window().getSize();
		System.out.println("The dimension of the browser is: " +dimension);
		System.out.println(dimension.width);
		System.out.println(dimension.height);
		System.out.println("=================================");
		System.out.println(driver.manage().window().getSize().getHeight());
		driver.quit();
	}

}