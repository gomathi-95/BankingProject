package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
	}
	
	//username
	@FindBy(name="username")
	private WebElement username;
	
	//password
	@FindBy(name="password")
	private WebElement password;
	
	//logIn
	@FindBy(xpath="//input[@value='Log In']")
	private WebElement login;
	
	@FindBy(xpath="//a[text()='Log Out']")
	private WebElement logout;
	
	public void enterUserName(String uname) {
	    username.sendKeys(uname);
	}

	public void enterPassword(String pw) {
	    password.sendKeys(pw);
	}
	public void clickOnLoginBtn() {
	    login.click();
	}
	
	public void clickOnLogoutBtn() {
	    logout.click();
	}
}
