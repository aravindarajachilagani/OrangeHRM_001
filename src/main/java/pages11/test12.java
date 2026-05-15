package pages11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert.ThrowingRunnable;

public class test12 {
	
	WebDriver driver;
	public test12(WebDriver driver){
		 this.driver= driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="(//input[@placeholder='Username'])")
	public WebElement username;
	

	@FindBy(xpath="(//input[@placeholder='Password'])[1]") 
	WebElement txt_password;
	
	@FindBy(xpath="(//button[normalize-space()='Login'])[1]") 
	WebElement btn_login;
	
	@FindBy(xpath="//button[normalize-space()='Upgrade']")
	 public  WebElement profile;
	
	//Action method
	
	public void  setusername(String user) {
		username.sendKeys(user);
	}
	
	public void setpassword(String pwd) {
		txt_password.sendKeys(pwd);
	}
	
	public void clickOnlogin() {
		try {
			btn_login.click();
			System.out.println("Clicked on login");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public boolean isProfileVisible() {
	    try {
	         return profile.isDisplayed();
	    } catch (Exception e) {
	       System.out.println("my profile is visible");
	    	return false;
	    }
	}
	
	
/*	public boolean isprofilevisible() {
		return profile.isDisplayed(); 
			
		
	}
	*/
		
	
	
/*	public void clickonlogin() {
		btn_login.click();
	} */
	
	
	
}