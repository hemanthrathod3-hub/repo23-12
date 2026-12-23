package com.webdriver_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SetSize {
public static void main(String[] args) throws InterruptedException {
	//launch
	WebDriver driver = new ChromeDriver();
	//fetch the dimension
	System.out.println(driver.manage().window().getSize());
	Thread.sleep(3000);
	//width =500,height=400
	Dimension dim=new Dimension(500,400);
	driver.manage().window().setSize(dim);
	//fetch the dimension
	System.out.println(driver.manage().window().getSize());
	Thread.sleep(3000);
	//width ==1000,height=700
	driver.manage().window().setSize(new Dimension(1000, 700));
	//fetch the dimension
	System.out.println(driver.manage().window().getSize());
	driver.quit();
	
}
}
