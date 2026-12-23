package com.tekpyramidtasks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DisabledElement {
	public static void main(String[] args) throws InterruptedException
{
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");

    // driver.get("https://demoapps.qspiders.com/ui/scenario?1");
    // driver.findElement(By.name("user_name")).sendKeys("admin");
    // driver.findElement(By.name("user_password")).sendKeys("admin");
    // driver.findElement(By.id("submitButton")).click();
    // System.out.println(driver.getTitle());
    // driver.findElement(By.linkText("Organizations")).click();

    // WebElement element = driver.findElement(By.xpath("(//td[contains(text(), 'Showing Records')])[2]"));

    Thread.sleep(2000);
    JavascriptExecutor js = (JavascriptExecutor) driver;
    WebElement disabledLink = driver.findElement(By.xpath("//li[text()='Disabled']"));
    js.executeScript("arguments[0].click()", disabledLink);
    WebElement nameTF = driver.findElement(By.id("name"));
    System.out.println(nameTF.isEnabled());
    js.executeScript("arguments[0].removeAttribute('disabled')", nameTF);
    System.out.println(nameTF.isEnabled());
    nameTF.sendKeys("tek");
    }

}
