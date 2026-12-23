package com.actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClickMethods {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts()
		       .implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demoapps.qspiders.com/ui/button?sublist=0");

		Actions act = new Actions(driver);

		// Normal Click
		WebElement yesButton = driver.findElement(By.id("btn"));
		act.click(yesButton).build().perform();

		Thread.sleep(2000);

		// Double Click
		WebElement doubleClickLink =
		        driver.findElement(By.linkText("Double Click"));

		act.click(doubleClickLink).perform();

		WebElement doubleButton =
		        driver.findElement(By.id("btn_a"));

		act.doubleClick(doubleButton).perform();

		Thread.sleep(2000);

		// Right Click
		WebElement rightClickLink =
		        driver.findElement(By.linkText("Right Click"));

		act.click(rightClickLink).perform();

		WebElement rightButton =
		        driver.findElement(By.xpath("//button[text()='Right Click']"));

		act.contextClick(rightButton).perform();	}
}
		