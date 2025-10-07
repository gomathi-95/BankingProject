package pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FundTransferPage {
	WebDriver driver;
	public FundTransferPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[text()='Transfer Funds']")
	private WebElement transferFundBtn;
	
	@FindBy(id="amount")
	private WebElement amount;
	
	@FindBy(id="fromAccountId")
	private WebElement fromAccount;
	
	@FindBy(id="toAccountId")
	private WebElement toAccount;
	
	@FindBy(xpath="//input[@value='Transfer']")
	private WebElement transfer;
	
	@FindBy(xpath ="//h1[text()='Transfer Complete!']")
	private WebElement successMsg;
	
	public void clickOnFundTransfer() {
		transferFundBtn.click();
	}
	
	public void enterAmount(String amt) {
	   amount.sendKeys(amt);
	}
	
	public void selectFromAccountId() {
	    Select fromAcc = new Select(fromAccount);
	    fromAcc.selectByIndex(0);
	}
	
	public void selectToAccountId() {
	    Select toAcc = new Select(toAccount);
	    toAcc.selectByIndex(0);
	}
	
	public void clickOnTransfer() {
		transfer.click();
	}
	public String successfullMessage() {
	   
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(successMsg));
	    return successMsg.getText();

	}
}
