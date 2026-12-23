package com.javascriptexecuter;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickingOnDisabledElement {
public static void main(String[] args) {
	 WebDriver driver = new ChromeDriver();

     driver.manage().window().maximize();

     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

     driver.get("https://www.oracle.com/java/technologies/javase-jdk27-doc-downloads.html");
     
     driver.findElement(By.linkText("27.0.1.0.2_doc-all.zip")).click();
     
     JavascriptExecutor js=(JavascriptExecutor) driver;
     
     js.executeScript("arguments[0].click()",driver.findElement(By.linkText("Download jdk-27.0.1.0.2_doc-all.zip")));
}
}
