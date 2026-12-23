package com.actionsclass;


 
	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.SearchContext;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class ShadowRoot {

	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");

	        // Login

	        // Locating the shadow host of username
	        WebElement shadowHostUN = driver.findElement(
	                By.xpath("(//div[@class='my-3'])[1]"));

	        SearchContext shadowRootUN = shadowHostUN.getShadowRoot();

	        shadowRootUN.findElement(
	                By.cssSelector("[placeholder='Enter your username']"))
	                .sendKeys("hfdghasf");
	        Thread.sleep(2000);

	        // Password
	        WebElement shadowHostPWD = driver.findElement(
	                By.xpath("(//div[@class='my-3'])[2]"));
	        Thread.sleep(2000);

	        SearchContext shadowRootPWD = shadowHostPWD.getShadowRoot();

	        shadowRootPWD.findElement(
	                By.cssSelector("[placeholder='Enter your password']"))
	                .sendKeys("jhghdj");

	        driver.findElement(
	                By.cssSelector("[type='submit']"))
	                .click();
	    }
	}


