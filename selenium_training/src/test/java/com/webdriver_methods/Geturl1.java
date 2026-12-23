package com.webdriver_methods;

	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

	public class Geturl1
	{
		public static void main(String [] args) 
		{
			//step1: launch chrome
		WebDriver driver=new ChromeDriver();
		//Step2: Navigate to google
		driver.get("https://www.google.com");
		}

	}


