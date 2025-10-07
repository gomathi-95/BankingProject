package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage{
	public RegistrationPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
	}
	
	//Register Link
	@FindBy(xpath="//a[text()='Register']") 
	private WebElement registrationLink; 
	
	//FirstName
	@FindBy(id="customer.firstName")
	private WebElement firstName;
	
	//LastName
	@FindBy(id="customer.lastName")
	private WebElement lastName;
	
	//Address
	@FindBy(id="customer.address.street")
	private WebElement address;
	
	//city
	@FindBy(id="customer.address.city")
	private WebElement city;
	
	//state
	@FindBy(id="customer.address.state")
	private WebElement state;
	
	//zipcode
	@FindBy(id="customer.address.zipCode")
	private WebElement zipCode;
	
	//phone
	@FindBy(id="customer.phoneNumber")
	private WebElement phone;
	
	//ssn
	@FindBy(id="customer.ssn")
	private WebElement ssn;
	
	//username
	@FindBy(id="customer.username")
	private WebElement cUserName;
		
	//password
	@FindBy(id="customer.password")
	private WebElement customerPW;
	
	//confirmpw
	@FindBy(id="repeatedPassword")
	private WebElement confirmPW;
	
	//RegisterButton
	@FindBy(xpath="//input[@value='Register']")
	private WebElement RegButton;
	
	
	public void clickRegisterLink() {
	    registrationLink.click();
	}

	public void enterFirstName(String fname) {
	    firstName.sendKeys(fname);
	}

	public void enterLastName(String lname) {
	    lastName.sendKeys(lname);
	}

	public void enterAddress(String addr) {
	    address.sendKeys(addr);
	}

	public void enterCity(String cityName) {
	    city.sendKeys(cityName);
	}

	public void enterState(String stateName) {
	    state.sendKeys(stateName);
	}

	public void enterZipCode(String zip) {
	    zipCode.sendKeys(zip);
	}

	public void enterPhone(String number) {
	    phone.sendKeys(number);
	}
	public void enterssn(String ssnNo) {
	    ssn.sendKeys(ssnNo);
	}
	public void entercUsername(String username) {
		cUserName.sendKeys(username);
	}
	public void entercustomerPW(String password) {
		customerPW.sendKeys(password);
	}
	public void enterconfirmPW(String confirm) {
		confirmPW.sendKeys(confirm);
	}
	public void clickRegisterButton() {
		RegButton.click();
	}

	}
