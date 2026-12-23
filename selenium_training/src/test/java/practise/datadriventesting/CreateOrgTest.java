package practise.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateOrgTest {
	public static void main(String[] args) throws IOException {
		// step1 get the java representation object of the physical file
				FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\commondata.properties");
			    
				//step2 using property class, loads all the keys
				Properties pobj = new Properties();
				pobj.load(fis);
				
				//step3 get the value based on key
				String BROWSER = pobj.getProperty("browser");
				String URL = pobj.getProperty("url");
				String USERNAME = pobj.getProperty("username");
				String PASSWORD = pobj.getProperty("password");
				
				//System.out.println(BROWSER);
		WebDriver driver = new FirefoxDriver();
		driver.get("http://49.249.29.4:8888/");
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		 driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		 driver.findElement(By.id("submitButton")).click();
		 driver.findElement(By.linkText("Organizations")).click();
		 driver.quit();
		 
	}

}
