package testclasses;


import java.time.Duration;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;

import org.testng.annotations.Test;

import pages.RegistrationPage;
import utilities.BaseClass;

public class Registration extends BaseClass{
	RegistrationPage rp;
	@BeforeClass
	public void setUp() {
		launchBrowser();
		rp = new RegistrationPage(driver);
	}

	@Test(priority = 1)
	public void registerValidation() throws Exception {
		rp.clickRegisterLink();
		rp.enterFirstName("Gomathi");
		rp.enterLastName("qa");
		rp.enterAddress("East street");
		rp.enterCity("chennai");
		rp.enterState("Tamilnadu");
		rp.enterZipCode("245");
		rp.enterPhone("31874");
		rp.enterssn("5462");
		rp.entercUsername("Gomathi");
		rp.entercustomerPW("mathi@qa");
		rp.enterconfirmPW("mathi@qa");
		rp.clickRegisterButton();
		Thread.sleep(10000);
		
	}
	@AfterClass
	public void quit() {
		closeBrowser();
	}

	
}
