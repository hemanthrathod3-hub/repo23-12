package com.webdriver_methods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetPosition {
public static void main(String[] args) {
	WebDriver driver = new ChromeDriver();
	//point coordinates = driver.manage().window().getPosition();
	System.out.println( "the position of default browser is :"+driver.manage().window().getPosition());
	
	System.out.println("x cordinates of the default browser is:"+driver.manage().window().getPosition().getX());
	System.out.println("x cordinates of the default browser is:"+driver.manage().window().getPosition().x);

	System.out.println("y cordinates of the default browser is:"+driver.manage().window().getPosition().getY());
	System.out.println("y cordinates of the default browser is:"+driver.manage().window().getPosition().y);
	
	driver.manage().window().maximize();
	System.out.println(driver.manage().window().getPosition());
	driver.quit();
	
	
	}

}
