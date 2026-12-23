package com.frames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage {
	public static void main(String[] args) {
	

		    // 1. Launch browser
		    WebDriver driver = new ChromeDriver();
		    driver.manage().window().maximize();
		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		    // 2. Navigate to URL
		    // http://automationexercise.com
		    driver.get("http://automationexercise.com");

		    // 3. Verify that home page is visible successfully
		    if (driver.getTitle().contains("Automation Exercise")) {
		        System.out.println("Home page is displayed");
		    } else {
		        System.out.println("Home page is not displayed");
		    }

		    // 4. Click on 'Signup / Login' button
		    driver.findElement(By.partialLinkText("Signup / Login")).click();

		    // 5. Verify 'New User Signup!' is visible
		    WebElement signUpText = driver.findElement(
		        By.xpath("//h2[text()='New User Signup!']")
		    );

		    if (signUpText.isDisplayed()) {
		        System.out.println("'New User Signup!' is visible");
		    } else {
		        System.out.println("'New User Signup!' is not visible");
		    }

		    // 6. Enter name and email address
		    driver.findElement(By.cssSelector("[data-qa='signup-name']")).sendKeys("hemanth");
		    driver.findElement(By.cssSelector("[data-qa='signup-email']")).sendKeys("1234h@gmail.com");
		    //7.Click 'Signup' button
		    driver.findElement(By.cssSelector("[data-qa='signup-button']")).click();
		    //8.Verify that 'ENTER ACCOUNT INFORMATION' is visible
		
		    WebElement enterAccountInfoText = driver.findElement(
		        By.xpath("//b[text()='ENTER ACCOUNT INFORMATION']")
		    );

		    if (enterAccountInfoText.isDisplayed()) {
		        System.out.println("'ENTER ACCOUNT INFORMATION' is visible");
		    } else {
		        System.out.println("'ENTER ACCOUNT INFORMATION' is not visible");
		    }
		    //fill details
		    // Select Title
		    driver.findElement(By.id("id_gender1")).click();

		    // Enter Password
		    driver.findElement(By.id("password")).sendKeys("Pass#12345");

		    // Select Day
		    Select dayDropdown = new Select(driver.findElement(By.id("days")));
		    dayDropdown.selectByValue("1");

		    // Select Month
		    Select monthDropdown = new Select(driver.findElement(By.id("months")));
		    monthDropdown.selectByValue("2");

		    // Select Year
		    Select yearDropdown = new Select(driver.findElement(By.id("years")));
		    yearDropdown.selectByValue("2012");
		    
		    // 10. Select checkbox 'Sign up for our newsletter!'
		    driver.findElement(By.id("newsletter")).click();

		    // 11. Select checkbox 'Receive special offers from our partners!'
		    driver.findElement(By.id("optin")).click();

		    // 12. Fill details: First name, Last name, Company, Address, etc.

		    driver.findElement(By.id("first_name")).sendKeys("Test");

		    driver.findElement(By.id("last_name")).sendKeys("Demo");

		    driver.findElement(By.id("company")).sendKeys("Qsp");

		    driver.findElement(By.id("address1")).sendKeys("Pune");

		    driver.findElement(By.id("address2")).sendKeys("Maharashtra");

		    // Select Country
		    Select countryDropdown = new Select(driver.findElement(By.id("country")));
		    countryDropdown.selectByValue("India");

		    driver.findElement(By.id("state")).sendKeys("Maharashtra");

		    driver.findElement(By.id("city")).sendKeys("Pune");

		    driver.findElement(By.id("zipcode")).sendKeys("456002");

		    driver.findElement(By.id("mobile_number")).sendKeys("9087654321");

		    // 13. Click 'Create Account' button
		    driver.findElement(By.cssSelector("[data-qa='create-account']")).click();

		    // 14. Verify that 'ACCOUNT CREATED!' is visible
		    WebElement accountCreatedText = driver.findElement(
		    	    By.xpath("//b[text()='Account Created!']")
		    	);

		    	if (accountCreatedText.isDisplayed()) {
		    	    System.out.println("'ACCOUNT CREATED!' is visible");
		    	} else {
		    	    System.out.println("'ACCOUNT CREATED!' is not visible");
		    	}
		    	//Click continue button
		    	driver.findElement(
		    		    By.cssSelector("[data-qa='continue-button']")
		    		).click();
		    	//verify the logged in as username is visible
		    	WebElement loggedInAsLink = driver.findElement(
		    		    By.partialLinkText("Logged in as")
		    		);

		    		if (loggedInAsLink.isDisplayed()) {
		    		    System.out.println("'Logged in as TestEngineer' is visible");
		    		} else {
		    		    System.out.println("'Logged in as TestEngineer' is not visible");
		    		}
		    		driver.quit();
		}
		
	}


