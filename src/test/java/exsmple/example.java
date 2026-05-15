package exsmple;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class example extends page {

	public example(WebDriver driver) {
		super(driver);
		
	}

	@FindBy(xpath="//input[@placeholder='Username']")
	WebElement username;
	
	  @FindBy(xpath="//input[@placeholder='Password']") 
		WebElement txt_password;
		
		@FindBy(xpath="//button[normalize-space()='Login']") 
		WebElement btn_login;
	
	
		public void setUsername(String user) {
			username.sendKeys(user);
		}


		public void setpassword(String pwd) {
			txt_password.sendKeys(pwd);
		}
		
		public void clickonlogin() {
			btn_login.click();
		}
		
}
