package com.javascriptexecuter;

	import org.openqa.selenium.By;
	import org.openqa.selenium.JavascriptExecutor;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import java.time.Duration;

	public class ScrollTillElement {

	    public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.amazon.in/");

	        WebElement ele = driver.findElement(By.xpath(
	                "//div[text()='Make Money with Us']"));

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("arguments[0].scrollIntoView(false)", ele);
	        Thread.sleep(2000);
	        js.executeScript("arguments[0].scrollIntoView(true)", ele);

	    }
	}
	
