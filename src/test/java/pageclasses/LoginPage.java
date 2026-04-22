package pageclasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPage {

	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Xpath
	@FindBy(xpath="//input[@name='username']")
	private WebElement username;
	
	@FindBy(xpath="//input[@name='password']")
	private WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement loginButton;
	
	@FindBy(xpath="//p[text()='Forgot your password? ']")
	private WebElement forgotPassword;
	
	//functions
	public void setValidusernameAndPassword() throws InterruptedException {
		Thread.sleep(4000);
		Assert.assertEquals("Username", username.getAttribute("placeholder"));
		username.sendKeys("Admin");
		Thread.sleep(4000);
		Assert.assertEquals("Password", password.getAttribute("placeholder"));
		password.sendKeys("admin123");
	}
	
	public void setInvalidusernameAndPassword() throws InterruptedException {
		Thread.sleep(4000);
		Assert.assertEquals("Username", username.getAttribute("placeholder"));
		username.sendKeys("Adminq");
		Thread.sleep(4000);
		Assert.assertEquals("Password", password.getAttribute("placeholder"));
		password.sendKeys("admin123@3");
	}
	
	public void clickEvent() throws InterruptedException {
		Thread.sleep(4000);
		Assert.assertTrue(loginButton.isDisplayed());
		loginButton.click();
	}

}
