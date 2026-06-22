package comcastCRMOrgTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericFileUtility.ExcelUtility;
import genericFileUtility.FileUtility;
import genericWebDriverUtility.JavaUtility;

public class CreateContactWithSupportDateTest {

	public static void main(String[] args) throws IOException {
		
		//create object
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
	
		//read common data from Json file
		String BROWSER=fLib.getDataFromPropertiesFile("browser");
		String URL=fLib.getDataFromPropertiesFile("url");
		String USERNAME=fLib.getDataFromPropertiesFile("username");
		String PASSWORD=fLib.getDataFromPropertiesFile("password");
		
					
	//read testScript data from excel file
	String lastName=eLib.getDataFromExcel("contact", 4, 2) + jLib.getRandomNumber() ;
		
		WebDriver driver=null;
		
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver( );
		}else {
			driver=new ChromeDriver();
		}
		
		//step 1 : login to app
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//step 2 : navigate to Organization module
		driver.findElement(By.linkText("Contacts")).click();
		
		//step 3 : click on create Organization button
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//step 4 : enter all the details and create new Organization
        String startDate=jLib.getSystemDateYYYYDDMM();
        String endDate=jLib.getRequiredDateYYYYDDMM(30);
		
		driver.findElement(By.name("lastname")).sendKeys(lastName);
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys("currentDate");
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(endDate);
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		//verify Header phone number into expected result
		String actstartDate=driver.findElement(By.id("jscal_field_support_start_date")).getText();
		if(actstartDate.equals(startDate)) {
			System.out.println(startDate + "information is verified==PASS");
		}else {
			System.out.println(startDate + "information is not verified==FAIL");
		}
		String actendDate=driver.findElement(By.id("jscal_field_support_end_date")).getText();
		if(actendDate.equals(endDate)) {
			System.out.println(endDate + "information is verified==PASS");
		}else {
			System.out.println(endDate + "information is not verified==FAIL");
		}

	}

}
