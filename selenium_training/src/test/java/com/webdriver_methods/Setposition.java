package com.webdriver_methods;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Setposition {
public static void main(String[] args) throws InterruptedException {
//launch Browser
	WebDriver driver=new ChromeDriver();
	
	System.out.println(driver.manage().window().getPosition());
	Thread.sleep(2000);
	Point point = new Point(100, 200);
	driver.manage().window().setPosition(point);
	System.out.println(driver.manage().window().getPosition());
	Thread.sleep(2000);
	driver.manage().window().setPosition(new Point(0, 0));
	System.out.println(driver.manage().window().getPosition());
	Thread.sleep(2000);
	driver.quit();
	
	}

}
