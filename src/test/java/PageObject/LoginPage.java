package PageObject;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import TestBase.baseclass;

public class LoginPage extends Basepage {

	
	  public LoginPage(WebDriver driver) {
	        super(driver);
	    }
	
	  @FindBy(xpath="//input[@placeholder='Username']") 
	WebElement txt_username;
	
	  @FindBy(xpath="//input[@placeholder='Password']") 
	WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']") 
	WebElement btn_login;
	
	@FindBy(xpath="//h6[text()='Dashboard']")
	WebElement dashboardText;
	
		
	//Action methods
	
	public void setUsername(String user) {
		txt_username.sendKeys(user);

	}
	
	public void setpassword(String pwd) {
		txt_password.sendKeys(pwd);
	}
	
	public void clicklogin() {
	
		btn_login.click();
	}
	
	public void waitForDashboard(){

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(dashboardText));
	}
	
	
}
