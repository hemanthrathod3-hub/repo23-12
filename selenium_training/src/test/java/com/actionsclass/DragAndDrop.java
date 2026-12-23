package com.actionsclass;
 
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;
	import java.time.Duration;

	public class DragAndDrop 
	{

	    public static void main(String[] args) throws InterruptedException 
	    {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");

	        WebElement draggable = driver.findElement(By.id("draggable"));

	        WebElement droppable = driver.findElement(By.id("droppable"));

	        Thread.sleep(2000);

	        // Drag and Drop
	        Actions act = new Actions(driver);

	        act.dragAndDrop(draggable, droppable).perform();

	        Thread.sleep(2000);

	        // Drag and Drop By
	        act.dragAndDropBy(draggable, 900, 300).perform();

	    }
	}

