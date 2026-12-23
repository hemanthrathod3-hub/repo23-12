package com.locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathBySurrondingmakemytrip {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.makemytrip.com/");
		Thread.sleep(9000);
		driver.findElement(By.cssSelector("[class='commonModal__close']")).click();
				Thread.sleep(2000);
		driver.findElement(By.xpath("//p[@data-cy='suoer:offerptl2]/../..//a")).click();
	
	}

}
