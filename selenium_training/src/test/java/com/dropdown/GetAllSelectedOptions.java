package com.dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetAllSelectedOptions {
public static void main(String[] args, Select sel) {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
	Select Sel=new Select(driver.findElement(By.id("select-multiple-native")));
	sel.selectByValue("Mens Casual Premium Slim Fit T-Shirts ");
	sel.selectByValue("Mens Cotton Jacket");
	sel.selectByValue("Mens Casual Slim Fit");
	List<WebElement> selectedOptions = Sel.getAllSelectedOptions();
	for (WebElement option : selectedOptions) {
		System.out.println(option.getText());
}
	driver.quit();
}
}
