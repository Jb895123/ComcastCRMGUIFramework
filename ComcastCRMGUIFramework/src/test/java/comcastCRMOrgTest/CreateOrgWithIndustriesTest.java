package comcastCRMOrgTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import genericFileUtility.ExcelUtility;
import genericFileUtility.FileUtility;
import genericWebDriverUtility.JavaUtility;

public class CreateOrgWithIndustriesTest {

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
	String orgName=eLib.getDataFromExcel("org", 4, 2) + jLib.getRandomNumber();
	String industry=eLib.getDataFromExcel("org", 4, 3);
	String type=eLib.getDataFromExcel("org", 4, 4);
				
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
				driver.findElement(By.linkText("Organizations")).click();
				
				//step 3 : click on create Organization button
				driver.findElement(By.xpath("//img[@title='Create Organizations...']")).click();
				
				//step 4 : enter all the details and create new Organization
				driver.findElement(By.name("accountname")).sendKeys(orgName);
				WebElement wbsele1=driver.findElement(By.name("Industry"));
				Select sel1=new Select(wbsele1);
				sel1.selectByVisibleText(industry);
				
				WebElement wbsele2=driver.findElement(By.name("accounttype"));
				Select sel2=new Select(wbsele2);
				sel2.selectByVisibleText(type);
				
				driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
					
				//verify the industries and type info
						String actIndustries=driver.findElement(By.id("dtlview_Industry")).getText();
						if(actIndustries.equals(industry)) {
							System.out.println(industry + "Information is verified=PASS");
						}else {
							System.out.println(industry + "Information is not verified=FAIL");
							
						}
						String actType=driver.findElement(By.id("dtlview_Industry")).getText();
						if(actType.equals(type)) {
							System.out.println(type + "Information is verified=PASS");
						}else {
							System.out.println(type + "Information is not verified=FAIL");
							
						}

	}

}
