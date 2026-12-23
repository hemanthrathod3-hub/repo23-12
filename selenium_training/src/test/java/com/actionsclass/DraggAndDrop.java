package com.actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DraggAndDrop {
	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();

		  driver.manage().window().maximize();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
	        // Locate source element
	        WebElement source = driver.findElement(By.id("draggable"));

	        // Locate target element
	        WebElement target = driver.findElement(By.id("droppable"));

	        // Create Actions class object
	        Actions act = new Actions(driver);
	        Thread.sleep(2000);
	        act.clickAndHold(source).moveToElement(target).release().perform();

	        Thread.sleep(2000);

	        act.release().perform();

	}

}
