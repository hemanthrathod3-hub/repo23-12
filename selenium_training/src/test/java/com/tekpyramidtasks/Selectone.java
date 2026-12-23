package com.tekpyramidtasks;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Selectone{
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demoapps.qspiders.com/ui/dropdown?sublist=0");
		 Thread.sleep(2000);
	
        Select country = new Select(
            driver.findElement(By.xpath("//select[option[text()='India']]")));
        country.selectByVisibleText("India");
  
        Select state = new Select(
            driver.findElement(By.xpath("//select[option[text()='Karnataka']]")));
        state.selectByValue("Karnataka");

        Select city = new Select(
            driver.findElement(By.xpath("//select[option[text()='Bijapur']]")));
        city.selectByVisibleText("Bijapur");
      
        
        //multi
        driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Select sel=new Select(driver.findElement(By.id("select-multiple-native")));
		sel.selectByValue("Mens Cotton Jacket");
		sel.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
		System.out.println(sel.getFirstSelectedOption().getText());
        // driver.quit();
    }
}
