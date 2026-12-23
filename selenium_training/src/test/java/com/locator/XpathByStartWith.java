package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByStartWith {
public static void main(String[] args) throws InterruptedException {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.wikipedia.org/");
	Thread.sleep(2000);
	driver.findElement(By.xpath("//strong[starts-with(text(),'Esp')]")).click();
	Thread.sleep(2000);
	driver.quit();
}
}
