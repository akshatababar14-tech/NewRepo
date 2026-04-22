package testclasses;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import baseclass.BaseClass;

public class LoginPageTestCase extends BaseClass{

	Logger LOG=LoggerFactory.getLogger(LoginPageTestCase.class);
	@Test
	public void loginToHRMapplicationWithvalidCredentials() throws InterruptedException {
		login.setValidusernameAndPassword();
		login.clickEvent();
	}
	
	@Test
	public void loginToHRMapplicationWithInvalidCredentials() throws InterruptedException {
		login.setInvalidusernameAndPassword();
		login.clickEvent();
	}
	
	@AfterMethod
	public void testMethodname(final ITestResult iTestResult) {
		if(iTestResult.isSuccess()) {
			LOG.info("*****login success******* :"+iTestResult.getMethod().getMethodName());
		}else {
			LOG.info("#######test case failed####### :"+iTestResult.getMethod().getMethodName());
		}
		
	}
}
