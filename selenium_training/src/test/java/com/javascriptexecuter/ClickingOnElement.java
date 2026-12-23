package com.javascriptexecuter;

		
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.WebElement;
		import org.openqa.selenium.JavascriptExecutor;
		import org.openqa.selenium.chrome.ChromeDriver;
		import java.time.Duration;

		public class ClickingOnElement {

		    public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();

		        driver.manage().window().maximize();

		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		        driver.get("https://demowebshop.tricentis.com/");

		        // Type mobile
		        driver.findElement(By.id("small-searchterms")).sendKeys("mobile");

		        WebElement searchButton = driver.findElement(
		                By.cssSelector("[type='submit']")
		        );

		        // Click using JSE
		        JavascriptExecutor js = (JavascriptExecutor) driver;
		        js.executeScript("arguments[0].click()", searchButton);

		    }
		}

