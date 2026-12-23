package com.tekpyramidtasks;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VtigerPagination6 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://49.249.29.4:8888/index.php?action=index&module=Home");
		 driver.findElement(By.name("user_name")).sendKeys("admin");
		 driver.findElement(By.name("user_password")).sendKeys("admin");
		 driver.findElement(By.id("submitButton")).click();
		 driver.findElement(By.linkText("Organizations")).click();
		 String orgName = "vivo15";
		 boolean flag = false;

		 while (flag == false)
		 {
		     Thread.sleep(1000);
		     List<WebElement> allOrg = driver.findElements( By.xpath("//a[@title='Organizations']"));

		     for (WebElement org : allOrg)
		     {
		         //System.out.println(org.getText());
		         if (org.getText().equals(orgName));
		         {
		             System.out.println("found");
		           //  org.click();
		             driver.findElement(By.xpath("//input[@value='Delete']")).click();
		             driver.switchTo().alert().dismiss();
		             
		             WebElement dropdown = driver.findElement(By.id("bas_searchfield"));
		             Select sel = new Select(dropdown);
		             // Enter organization name
			        // driver.findElement(By.name("search_text")).sendKeys("qspiders948");
		             sel.selectByVisibleText("Organization Name");

		             driver.findElement(By.name("submit")).click();
 
		             flag = true;
		             break;
		         }
		     }

		     if (flag == false)
		     {
		         driver.findElement(By.xpath("//img[@src='themes/images/next.gif']")).click();
		     }
		 }
	}
	 
}