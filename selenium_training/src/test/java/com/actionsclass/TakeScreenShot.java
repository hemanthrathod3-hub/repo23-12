package com.actionsclass;
	import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.io.FileHandler;

	public class TakeScreenShot {

	    public static void main(String[] args) throws InterruptedException, IOException {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://demoapps.qspiders.com/ui/shadow");
	        Thread.sleep(4000);

	        // Taking screenshot
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        File trg = new File(
	            "C:\\Users\\Lenovo\\OneDrive\\Documents\\sc\\demoss.png"
	        );
	        FileHandler.copy(src, trg);
	    }
	}

