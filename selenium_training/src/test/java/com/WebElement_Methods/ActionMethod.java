package com.WebElement_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionMethod {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui?scenario=1");
		Thread.sleep(4000);
		//write the username
		WebElement nameTextfield = driver.findElement(By.id("name"));
		//email
		WebElement emailidTextfield = driver.findElement(By.id("email"));
		//password
		WebElement passwordTextfield = driver.findElement(By.id("password"));
		//entering data
		 nameTextfield.sendKeys("Hemanth");
		 emailidTextfield.sendKeys("he@gmail.com");
		 passwordTextfield.sendKeys("Hemanth123");
		 Thread.sleep(2000);
		 //clearing the written text
		 nameTextfield.clear();
		 emailidTextfield.clear();
		 passwordTextfield.clear();
		 Thread.sleep(2000);
		 //re entering the text
		 nameTextfield.sendKeys("Handsome");
		 emailidTextfield.sendKeys("Hemanth@gmail.com");
		 passwordTextfield.sendKeys("Hemanth143");
		 Thread.sleep(2000);
		 //submit the form
		 passwordTextfield.submit();
		 
	}

}
