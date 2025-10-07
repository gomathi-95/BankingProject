package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BillPayPage {
	WebDriver driver;
	public BillPayPage(WebDriver driver) {
        PageFactory.initElements(driver, this);

}
	@FindBy(xpath="//a[text()='Bill Pay']")
	private WebElement billPayBtn;
	
	@FindBy(name="payee.name")
	private WebElement payeeName;
	
	@FindBy(name="payee.address.street")
	private WebElement payeeAddr;
	
	@FindBy(name="payee.address.city")
	private WebElement payeeCity;
	
	@FindBy(name="payee.address.state")
	private WebElement payeeState;
	
	@FindBy(name="payee.address.zipCode")
	private WebElement payeeZipCode;
	
	@FindBy(name="payee.phoneNumber")
	private WebElement payeeNumber;
	
	@FindBy(name="payee.accountNumber")
	private WebElement payeeAccNo;
	
	@FindBy(name="verifyAccount")
	private WebElement verifyAcc;
	
	@FindBy(name="amount")
	private WebElement billAmount;
	
	@FindBy(name="fromAccountId")
	private WebElement fromAcc;
	
	
	@FindBy(xpath="//input[@value='Send Payment']")
	private WebElement sendPaymentBtn;
	
	@FindBy(xpath = "//h1[text()='Bill Payment Complete']")
	private WebElement billPaymentSuccessMsg;
	
	public void clickOnBillPay() {
		billPayBtn.click();
	}
	
	public void enterPayeeName(String pName) {
		payeeName.sendKeys(pName);
	}
	
	public void enterPayeeAddress(String pAdd) {
		payeeAddr.sendKeys(pAdd);
	}
	
	public void enterPayeeCity(String pCity) {
		payeeCity.sendKeys(pCity);
	}
	
	public void enterPayeeState(String pState) {
		payeeState.sendKeys(pState);
	}
	
	public void enterPayeeZipCode(String pZipCode) {
		payeeZipCode.sendKeys(pZipCode);
	}
	
	public void enterPayeeNumber(String pNumber) {
		payeeNumber.sendKeys(pNumber);
	}
	
	public void enterPayeeAccNo(String pAccNo) {
		payeeAccNo.sendKeys(pAccNo);
	}
	
	public void enterverifyAcc(String verifyAccNo) {
		verifyAcc.sendKeys(verifyAccNo);
	}
	
	public void enterBillAmount(String billAmt) {
		billAmount.sendKeys(billAmt);
	}
	
	public void selectFromAccount() {
	    Select fromAccId = new Select(fromAcc);
	    fromAccId.selectByIndex(0);
	}
	
	public void clickOnsendPayment() {
		sendPaymentBtn.click();
	}
	
	public String getBillPaymentSuccessMessage() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(billPaymentSuccessMsg));
	    return billPaymentSuccessMsg.getText();
	}

	
	
	
	


}
