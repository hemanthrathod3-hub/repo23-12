package com.tekpyramidtasks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.redbus.in/");
		driver.findElement(By.id("srcinput")).sendKeys("mumbai");
		driver.findElement(By.xpath("//*[contains(@aria-label,'Borivali East')]")).click();
		driver.findElement(By.id("destinput")).sendKeys("bengalore");
	    driver.findElement(By.xpath("//div[@role='heading' and text()='Bengaluru (All Locations)']")).click();
	    driver.findElement(By.xpath("//div[@aria-label='Select date of journey']")).click();
	    driver.findElement(By.xpath("//span[text()='13']")).click();
	    driver.findElement(By.xpath("//button[@aria-label='Search buses']")).click();
        String text = driver.findElement(By.xpath("//span[text()='68 buses']")).getText();
        Thread.sleep(3000);
        System.out.println(text);
        //Action act =new Action(driver);
        
}
}	

