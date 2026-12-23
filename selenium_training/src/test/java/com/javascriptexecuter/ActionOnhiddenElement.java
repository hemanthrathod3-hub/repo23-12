package com.javascriptexecuter;

	import java.time.Duration;
	import org.openqa.selenium.*;
	import org.openqa.selenium.chrome.ChromeDriver;

	public class ActionOnhiddenElement {

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://www.facebook.com/reg/?entry_point=login");

	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        js.executeScript("arguments[0].click()",
	                driver.findElement(By.xpath(
	                "//span[text()='Gender']/../../../../../..//div[@class='x6s0dn4 x78zum5 x14ju556']")));

	        js.executeScript("arguments[0].click()",
	                driver.findElement(By.xpath("//div[text()='Custom']")));

	        js.executeScript("arguments[0].value='Don t want to mention'",
	                driver.findElement(By.xpath("//input[contains(@id,'r_q')]")));

	    }
	}


