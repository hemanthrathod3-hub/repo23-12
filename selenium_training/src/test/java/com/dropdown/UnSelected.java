package com.dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UnSelected 
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().fullscreen();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/books");
		Select Sel=new Select(driver.findElement(By.id("products-orderby")));
		List<WebElement> allOptions = Sel.getOptions();
		for (WebElement option : allOptions) {
			System.out.println(option.getText());
		}
			List<WebElement> selectedOptions = Sel.getAllSelectedOptions();
			for (WebElement option : selectedOptions) {
				System.out.println(option.getText());
		}
		driver.quit();
	}
}
		

