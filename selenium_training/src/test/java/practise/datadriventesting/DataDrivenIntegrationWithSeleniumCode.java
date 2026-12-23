package practise.datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DataDrivenIntegrationWithSeleniumCode {
public static void main(String[] args) throws IOException {
	 // Read common data from properties file
    FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\commondata.properties");
    Properties pobj = new Properties();
	pobj.load(fis);
	String BROWSER = pobj.getProperty("browser");
	String URL = pobj.getProperty("url");
	String USERNAME = pobj.getProperty("username");
	String PASSWORD = pobj.getProperty("password");
	
    // Read testScript data from Excel file
    FileInputStream fis1 = new FileInputStream("C:\\Users\\Lenovo\\OneDrive\\Desktop\\testdata\\testscriptdata.xlsx.xlsx");
    Workbook wb = WorkbookFactory.create(fis1);
    Sheet sh = wb.getSheet("org");
    Row row = sh.getRow(1);
    String orgName = row.getCell(2).toString();
    wb.close();
    WebDriver driver = null;
    
    if (BROWSER.equals("chrome")) {
        driver = new ChromeDriver();
    } else if (BROWSER.equals("firefox")) {
        driver = new FirefoxDriver();
    } else if (BROWSER.equals("edge")) {
        driver = new EdgeDriver();
    } else {
        driver = new ChromeDriver();
    }

    // Step 1: Login to app
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
    driver.get(URL);
    driver.findElement(By.name("user_name")).sendKeys(USERNAME);
    driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
    driver.findElement(By.id("submitButton")).click();
    
    // Step 2: Navigate to Organization module
    driver.findElement(By.linkText("Organizations")).click();
    
  //step 3 : click on "create Organization" Button
    driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();

    //step 4 : enter all the details & create new Organization
    driver.findElement(By.name("accountname")).sendKeys("facebook1");
    driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

    //step 5 : logout
    Actions act = new Actions(driver);
    act.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
    driver.findElement(By.linkText("Sign Out")).click();
    driver.quit();


	
}
}
