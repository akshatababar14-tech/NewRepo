package baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import pageclasses.LoginPage;

public class BaseClass {

	public WebDriver driver;
	public LoginPage login;
	
	@BeforeMethod
	public void setUp() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));	
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");  
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));	
	//}
		
	//@BeforeClass
	//public void ObjectCreation() {
		login=new LoginPage(driver);
	}
	
	@AfterMethod
	public void closeApplication() {
		driver.quit();
	}
}
