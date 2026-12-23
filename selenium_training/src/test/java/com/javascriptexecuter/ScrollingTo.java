 package com.javascriptexecuter;

	import java.time.Duration;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class ScrollingTo 
	{

	    public static void main(String[] args) throws InterruptedException 
	    {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://www.amazon.in/");
	        Thread.sleep(2000);

	        // Scroll using JavascriptExecutor

	        // 1. Create JavascriptExecutor object
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        // 2. Execute scroll script
	        js.executeScript("window.scrollTo(0,500)");
	    }
	}
	
