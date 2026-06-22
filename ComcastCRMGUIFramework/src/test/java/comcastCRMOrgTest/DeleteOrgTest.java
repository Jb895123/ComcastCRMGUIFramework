package comcastCRMOrgTest;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericFileUtility.ExcelUtility;
import genericFileUtility.FileUtility;
import genericWebDriverUtility.JavaUtility;
import genericWebDriverUtility.WebDriverUtility;
import objectrepositoryutility.CreatingNewOrganizationPage;
import objectrepositoryutility.HomePage;
import objectrepositoryutility.LoginPage;
import objectrepositoryutility.OrganizationInfoPage;
import objectrepositoryutility.OrganizationsPage;

public class DeleteOrgTest {

    public static void main(String[] args) throws EncryptedDocumentException, IOException {

        // create object
        FileUtility fLib = new FileUtility();
        ExcelUtility eLib = new ExcelUtility();
        JavaUtility jLib = new JavaUtility();
        WebDriverUtility wLib = new WebDriverUtility();

        // read common data from properties file
        String BROWSER = fLib.getDataFromPropertiesFile("browser");
        String URL = fLib.getDataFromPropertiesFile("url");
        String USERNAME = fLib.getDataFromPropertiesFile("username");
        String PASSWORD = fLib.getDataFromPropertiesFile("password");

        // read test data from excel
        String orgName = eLib.getDataFromExcel("org", 10, 2) + jLib.getRandomNumber();

        WebDriver driver = null;

        // launch browser
        if (BROWSER.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();

        } else if (BROWSER.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        } else if (BROWSER.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        } else {

            driver = new ChromeDriver();
        }

        // step 1 : login to app
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

        driver.get(URL);

        LoginPage lp = new LoginPage(driver);

        lp.loginToapp(USERNAME, PASSWORD);

        // step 2 : navigate to Organization module
        HomePage hp = new HomePage(driver);

        hp.getOrgLink().click();

        // step 3 : click on create Organization button
        OrganizationsPage cnp = new OrganizationsPage(driver);

        cnp.getCreateNewOrgBtn().click();

        // step 4 : enter all the details and create new Organization
        CreatingNewOrganizationPage cnop =
                new CreatingNewOrganizationPage(driver);

        cnop.createOrg(orgName);

        // verify Header msg expected result
        OrganizationInfoPage oip =
                new OrganizationInfoPage(driver);

        String actOrgName =
                oip.getHeaderMsg().getText();

        if (actOrgName.contains(orgName)) {

            System.out.println(orgName + " verified == PASS");

        } else {

            System.out.println(orgName + " not verified == FAIL");
        }

        // go back to Organizations page
        hp.getOrgLink().click();

        // search for Organization
        cnp.getSearchEdt().sendKeys(orgName);

        wLib.select(cnp.getSearchDD(), "Organization Name");

        cnp.getSearchBtn().click();

        // delete org
        driver.findElement(
                By.xpath("//a[text()='" + orgName
                        + "']/../../td[8]/a[text()='del']")
        ).click();

        // logout
        hp.logout();

        driver.quit();
    }
}