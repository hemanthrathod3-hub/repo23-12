package com.webdriver_methods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationMethods {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		//launch Browser
		WebDriver driver =  new ChromeDriver();
		//maximize the amazon.in
		driver.get("https://www.amazon.com/");
		//wait for 3s
		Thread.sleep(3000);
		//navigate to flipkart
		driver.navigate().to("https://www.flipkart.com/");
		//wait for 3s
		Thread.sleep(3000);
		//navigate to ebay using to (url)
		URL url = new URL("https://www.ebay.com/");
		driver.navigate().to(url);
		Thread.sleep(3000);
		//navigate to myntra
		driver.navigate().to("https://www.myntra.com/");
		Thread.sleep(3000);
		driver.navigate().back();
		//quit browser
		driver.quit();
	}

}
