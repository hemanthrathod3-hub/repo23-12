package com.actionsclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.WheelInput;
import org.openqa.selenium.interactions.WheelInput.ScrollOrigin;

import java.time.Duration;

public class ScrollByOriginal {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://demowebshop.tricentis.com/");

        Thread.sleep(2000);

        Actions act = new Actions(driver);

        // Create an origin point
        ScrollOrigin origin = WheelInput.ScrollOrigin.fromElement(
                driver.findElement(By.xpath("//strong[.='Community poll']")));

        act.scrollFromOrigin(origin, 0, 500).perform();

    }
}