package testclasses;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.LoginPage;

import utilities.BaseClass;

public class LoginTest extends BaseClass{
	LoginPage lp;
	@BeforeClass
	public void setUp() {
		launchBrowser();
		lp = new LoginPage(driver);
	}
	
	@Test
	public void loginValidation() {
		lp.enterUserName("gomathi");
		lp.enterPassword("mathi@qa");
		lp.clickOnLoginBtn();
	}
}
