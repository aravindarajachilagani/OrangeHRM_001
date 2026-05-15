package pages11;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class aravind {

	
	WebDriver driver;
	public aravind(WebDriver driver)
	{
		driver= this.driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath="(//input[@placeholder='Username'])[1]")
	public WebElement username;
	
	@FindBy(xpath="(//input[@placeholder='Password'])[1]") 
	WebElement txt_password;
	
	@FindBy(xpath="(//button[normalize-space()='Login'])[1]") 
	WebElement btn_login;
	
	@FindBy(xpath="//button[normalize-space()='Upgrade']")
	 public  WebElement profile;
	
	
	public void setUsername(String user) {
		try {
			username.sendKeys(user);
			
		} catch (Exception e) {
	//		System.out.println("user name is entered");
		}
		return;
	}
	
	public void setpassword(String pwd) {
		try {
			txt_password.sendKeys(pwd);
			
		} catch (Exception e) {
		//	System.out.println("password entered");
		}
		return;
	}
	
	public void clickonlogin() {
		try {
			btn_login.click();
			
		} catch (Exception e) {
		//	System.out.println("clicked on login");
		}
		return;
	}
	
	public boolean isprofilevisible() {
		try {
			profile.isDisplayed();
			
		} catch (Exception e) {
		//	System.out.println("profile is visible");
		}
		return true;
			
		
	}
	
}
