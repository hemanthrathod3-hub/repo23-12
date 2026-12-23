package com.actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseMovement {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");

		// Mouse Hover
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(By.id("hover"))).perform();

		Thread.sleep(2000);

		// Hover and click
		act.moveToElement(driver.findElement(By.id("click"))).click().perform();
	}

}
