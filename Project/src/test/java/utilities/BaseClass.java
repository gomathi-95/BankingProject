package utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass {
	public static WebDriver driver;
	
	public String readDataFromPropertyFile(String key) {
		FileReader fr = null;
		try {
			 fr = new FileReader("./config.properties");
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();}
			Properties prop = new Properties();
			try {
				prop.load(fr);
			} catch (IOException e) {
				e.printStackTrace();
			}return prop.getProperty(key);
	}
	public void launchBrowser() {
		String browserName = readDataFromPropertyFile("browser");
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
		}
		if(browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		}
		driver.get(readDataFromPropertyFile("url"));
		
	}
	public String getPageTitle() {
		return driver.getTitle();
	}
	public void sendKeys(WebElement element, String text) {
		element.sendKeys(text);
	}
	public void clickOnAElement(WebElement element) {
		element.click();
	}
	public void implicictyWait(long sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}
	
	public void closeBrowser() {
		driver.quit();
	}

}
