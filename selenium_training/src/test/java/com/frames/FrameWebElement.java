package com.frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameWebElement {
	 public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://timesofindia.indiatimes.com/?from=mdr");
	        driver.switchTo().frame(2);
	        WebElement flyingFrameImg=driver.findElement(By.xpath("//div[@id='Frame_1']/child::img"));
	        System.out.println(flyingFrameImg.getDomAttribute("src"));

	 }
	 }
