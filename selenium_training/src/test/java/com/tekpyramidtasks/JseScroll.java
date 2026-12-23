package com.tekpyramidtasks;

import java.lang.classfile.instruction.ConstantInstruction.ArgumentConstantInstruction;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JseScroll {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/login");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		//sroll 
		js.executeScript("window.scrollBy(0,500)");
		//scroll to bottom
		 js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

    }
}
