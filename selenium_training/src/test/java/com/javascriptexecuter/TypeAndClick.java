package com.javascriptexecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TypeAndClick {
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();

	     driver.manage().window().maximize();

	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	     driver.get("https://demowebshop.tricentis.com/");
	     
	     JavascriptExecutor js=(JavascriptExecutor) driver;
	     //enter text
	     js.executeScript("arguments[0].value ='mobile'",driver.findElement(By.id("small-searchterms")));
	     //click
	     js.executeScript("arguments[0].click()",driver.findElement(By.cssSelector("[type='submit']")));
}
}