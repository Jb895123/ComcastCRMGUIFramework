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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;

import genericFileUtility.ExcelUtility;
import genericFileUtility.FileUtility;
import genericWebDriverUtility.JavaUtility;
import objectrepositoryutility.CreatingNewOrganizationPage;
import objectrepositoryutility.HomePage;
import objectrepositoryutility.LoginPage;
import objectrepositoryutility.OrganizationInfoPage;
import objectrepositoryutility.OrganizationsPage;

public class CreateOrgTest {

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
	String lastName=eLib.getDataFromExcel("org", 1, 2) + jLib.getRandomNumber() ;
		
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
		
		//LoginPage lp=PageFactory.initElements(driver, LoginPage.class);
		
		/*lp.getUsernameEdt().sendKeys("admin");
		lp.getPasswordEdt().sendKeys("admin");
		lp.getLoginBtn().click();*/
		
		//lp.loginToapp("admin", "admin");
		
		LoginPage lp=new LoginPage(driver);
		lp.loginToapp("admin", "admin");
		
		//step 2 : navigate to Organization module
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		
		//step 3 : click on create Organization button
		OrganizationsPage cnp=new OrganizationsPage(driver);
		cnp.getCreateNewOrgBtn().click();
		
		//step 4 : enter all the details and create new Organization
		CreatingNewOrganizationPage cnop=new CreatingNewOrganizationPage(driver);
		String orgName = null;
		cnop.createOrg(orgName);
		
		//verify Header msg expected result
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String actOrgName=oip.getHeaderMsg().getText();
		if(actOrgName.contains(orgName)) {
			System.out.println(orgName + " name is verified==PASS");
			}else {
				System.out.println(orgName + " name is not verified==FAIL");
			}
		
		//step-5 : logout
		hp.logout();
		 
		driver.quit();

	}

}
