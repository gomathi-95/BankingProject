package testclasses;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.BillPayPage;
import pages.LoginPage;
import utilities.BaseClass;

public class BillPay extends BaseClass{
	BillPayPage bp;
	LoginPage lp;
	@BeforeClass
	public void setUp() {
		launchBrowser();
		bp = new BillPayPage(driver);
		lp = new LoginPage(driver);
	}
	@Test(priority = 4)
	public void loginValidation() {
		lp.enterUserName("Gomathi");
		lp.enterPassword("mathi@qa");
		lp.clickOnLoginBtn();
	}
	@Test(priority = 5)
	public void BillPayValidation() {
		bp.clickOnBillPay();
		bp.enterPayeeName("gomathi");
		bp.enterPayeeAddress("west street");
		bp.enterPayeeCity("Hyderabad");
		bp.enterPayeeState("Telegana");
		bp.enterPayeeZipCode("54654");
		bp.enterPayeeNumber("99872313");
		bp.enterPayeeAccNo("54663");
		bp.enterverifyAcc("54663");
		bp.enterBillAmount("1200");
		bp.selectFromAccount();
		bp.clickOnsendPayment();
		
		
		String successMsg = bp.getBillPaymentSuccessMessage();
	    Assert.assertEquals(successMsg, "Bill Payment Complete");
	    lp.clickOnLogoutBtn();		
	}
	@AfterClass
	public void quit() {
		closeBrowser();
	}
	
}
