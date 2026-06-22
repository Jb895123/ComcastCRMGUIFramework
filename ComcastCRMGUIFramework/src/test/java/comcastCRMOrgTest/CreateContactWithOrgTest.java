package comcastCRMOrgTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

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
import genericWebDriverUtility.WebDriverUtility;

public class CreateContactWithOrgTest {

	public static void main(String[] args) throws IOException {
		
		//create object
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib=new ExcelUtility();
		JavaUtility jLib=new JavaUtility();
		WebDriverUtility wLib=new WebDriverUtility();
	
		//read common data from Json file
		String BROWSER=fLib.getDataFromPropertiesFile("browser");
		String URL=fLib.getDataFromPropertiesFile("url");
		String USERNAME=fLib.getDataFromPropertiesFile("username");
		String PASSWORD=fLib.getDataFromPropertiesFile("password");
		
					
	//read testScript data from excel file
	String orgName=eLib.getDataFromExcel("contact", 7, 2) + jLib.getRandomNumber() ;
	String contactLastName=eLib.getDataFromExcel("contact", 7, 3);
				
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
				wLib.waitForPageToLoad(driver);
				driver.get(URL);
				
				driver.findElement(By.name("user_name")).sendKeys(USERNAME);
				driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
				driver.findElement(By.id("submitButton")).click();
				
				//step 2 : navigate to Organization module
				driver.findElement(By.linkText("Organizations")).click();
				
				//step 3 : click on create Organization button
				driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
				
				//step 4 : enter all the details and create new Organization
				driver.findElement(By.name("accountname")).sendKeys(orgName);
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				//verify Header phone number info expected result
				String headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerinfo.contains(orgName)) {
					System.out.println(orgName + "header verified=PASS");
				}else {
					System.out.println(orgName + "header verified=FAIL");
				}
				
				//step 5 : navigate to organization module
				driver.findElement(By.linkText("Contacts")).click();
				
				//step 6 : click on create organization button
				driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
				
				//step 7 : enter all the details and create new Organization
				driver.findElement(By.name("lastname")).sendKeys(contactLastName);
				driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
				
				//switch to child window
				wLib.switchNewBrowserTab(driver, "module=Accounts");

				driver.findElement(By.name("search_text")).sendKeys(orgName);
				driver.findElement(By.name("search")).click();
				driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
				
				//switch to parent window
				wLib.switchNewBrowserTab(driver, "Contacts&action");
				
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
				
				//verify header phone number info expected result
				headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
				if(headerinfo.contains(contactLastName)) {
					System.out.println(contactLastName + "header verified=PASS");
				}else {
					System.out.println(contactLastName + "header verified=FAIL");
				}
				//verify header orgName info expected result
				String actOrgName=driver.findElement(By.id("mouseAra_Organization Name")).getText();
				System.out.println(actOrgName);
				if(actOrgName.trim().equals(orgName)) {
					System.out.println(orgName + "information is created=PASS");
				}else {
					System.out.println(orgName + "information is not created=FAIL");
				}
				
				

	}

}
