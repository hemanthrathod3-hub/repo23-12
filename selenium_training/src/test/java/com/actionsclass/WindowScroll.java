package com.actionsclass;


		import java.time.Duration;
		import org.openqa.selenium.By;
		import org.openqa.selenium.WebDriver;
		import org.openqa.selenium.chrome.ChromeDriver;
		import org.openqa.selenium.interactions.Actions;

		public class WindowScroll
		{

		    public static void main(String[] args) throws InterruptedException
		    {

		        WebDriver driver = new ChromeDriver();

		        driver.manage().window().maximize();

		        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		        driver.get("https://demowebshop.tricentis.com/");

		        Thread.sleep(2000);

		        // Scroll to element
		        Actions act = new Actions(driver);

		        act.scrollToElement(driver.findElement(By.xpath(
		                "//strong[.='Featured products']"))).pause(2000).scrollToElement(driver.findElement(
		                        By.linkText("Simple Computer"))).perform();
		        Thread.sleep(2000);
		      
		        //scrollByAmount
		  
		        act.scrollByAmount(0,200).pause(2000).scrollByAmount(0, -400).perform();
		    
		    }

}
