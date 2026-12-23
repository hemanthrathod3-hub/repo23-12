package com.frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomationExercise {
	public static void main(String[] args) {
		
	   WebDriver driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

       driver.get("https://www.automationexercise.com/");
       
       {
//   		1. Launch browser
   		WebDriver driver1 = new ChromeDriver();
   		driver1.manage().window().maximize();
   		driver1.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//   		2. Navigate to url 'http://automationexercise.com'
   		driver1.get("http://automationexercise.com");
//   		3. Verify that home page is visible successfully
   		WebElement homeAdSlider = driver1.findElement(By.id("slider-carousel"));
   		if (homeAdSlider.isDisplayed()) {
   			System.out.println("Home page is Displayed");
   		} else {
   			System.out.println("Home is not displayed");
   		}
//   		4. Click on 'Signup / Login' button
   		driver1.findElement(By.partialLinkText("Signup / Login")).click();
//   		5. Verify 'Login to your account' is visible
   		WebElement loginText = driver1.findElement(By.xpath("//h2[text()='Login to your account']"));
   		if (loginText.isDisplayed()) {
   			System.out.println("'Login to your account' is Displayed");
   		} else {
   			System.out.println("'Login to your account' is not displayed");
   		}
//   		6. Enter correct email address and password
   		driver1.findElement(By.name("email")).sendKeys("hivarkarvaibha@gmail.com");
   		driver1.findElement(By.name("password")).sendKeys("Pass@123");
//   		7. Click 'login' button
   		driver1.findElement(By.cssSelector("[data-qa='login-button']")).click();
//   		8. Verify that 'Logged in as username' is visible
   		WebElement loggedInAsLink = driver1.findElement(By.partialLinkText("Logged in as "));
   		if (loggedInAsLink.isDisplayed()) {
   			System.out.println("'Logged in as demo' is Displayed");
   		} else {
   			System.out.println("'Logged in as demo' is not displayed");
   		}	
//   		9. Click 'Delete Account' button
   		driver1.findElement(By.partialLinkText("Delete Account")).click();
   		//Switch the control to the AD frame
   		driver1.switchTo().frame("aswift_3");
   		// Handling the popup
   		driver1.findElement(By.id("dismiss-button-element")).click();
   		//switch the control back to the main page
   		driver1.switchTo().defaultContent();
//   		10. Verify that 'ACCOUNT DELETED!' is visible
   		WebElement accountDeletedText = driver1.findElement(By.cssSelector("[data-qa='account-deleted']"));
   		if (accountDeletedText.isDisplayed()) {
   			System.out.println("'ACCOUNT DELETED!' is Displayed");
   		} else {
   			System.out.println("'ACCOUNT DELETED!' is not displayed");
   		}

   	}

}
}
