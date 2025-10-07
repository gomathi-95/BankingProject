package testclasses;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.FundTransferPage;
import pages.LoginPage;
import utilities.BaseClass;

public class FundTransfer extends BaseClass{
	FundTransferPage fp;
	LoginPage lp;
	@BeforeClass
	public void setUp() {
		launchBrowser();
		fp = new FundTransferPage(driver);
		lp = new LoginPage(driver);
	}
	@Test(priority = 2)
	public void loginValidation() {
		lp.enterUserName("Gomathi");
		lp.enterPassword("mathi@qa");
		lp.clickOnLoginBtn();
	}
	@Test(priority = 3)
	public void FundTransferTest() {
		fp.clickOnFundTransfer();
		fp.enterAmount("100");
		fp.selectFromAccountId();
		fp.selectToAccountId();
		fp.clickOnTransfer();
		
		String successMsg = fp.successfullMessage();
	    Assert.assertEquals(successMsg, "Transfer Complete!");
	lp.clickOnLogoutBtn();
		
	}
	@AfterClass
	public void quit() {
		closeBrowser();
	}
	
}
