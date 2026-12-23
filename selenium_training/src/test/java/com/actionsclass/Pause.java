package com.actionsclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Pause {
	

	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");

	        WebElement draggable = driver.findElement(By.id("draggable"));

	        WebElement droppable = driver.findElement(By.id("droppable"));

	        Actions act = new Actions(driver);

	        act.clickAndHold(draggable).release(droppable).perform();

	        // Pause(Duration)

	        act.clickAndHold(draggable)
	           .pause(Duration.ofSeconds(4))
	           .release(droppable)
	           .clickAndHold()
	           .pause(Duration.ofSeconds(2))
	           .release(driver.findElement(By.id("hover")))
	           .perform();

	    }
	}

