package com.frames;

	import java.time.Duration;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class FrameIndex {

	    public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");

	        // Switching the control from main page to the frame

	        WebElement frame = driver.findElement
	                (By.cssSelector("[class='w-full h-96']"));
	        driver.switchTo().frame(frame);
	        driver.findElement(By.id("username")).sendKeys("test");
	        driver.findElement(By.id("password")).sendKeys("Test");
	        Thread.sleep(2000);
	        driver.findElement(By.id("submitButton")).click();
	        driver.quit();

	    }
	}


