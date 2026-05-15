package PageObject;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import TestBase.baseclass;

public class EmployyePage extends Basepage{

	
	public EmployyePage(WebDriver driver)
	{
		super(driver);
	}
	
//	@FindBy(xpath="//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[2]") 
	@FindBy(xpath="//span[normalize-space()='PIM']") 
	WebElement PIM;
	
	public void clickPIM() {
		
		PIM.click();
	}
	
	@FindBy(xpath="//button[normalize-space()='Add']") 
	//@FindBy(xpath="(//button[normalize-space()='Add'])[1]")
	WebElement AddEmployee;
	
	public void ClickAddEmployee() {
	 AddEmployee.click();
		
		
	}
	
	@FindBy(xpath="//input[@placeholder='First Name']")
	WebElement txt_firstNameEmployee;
	
	public void setFirstname(String FirstName) {
		txt_firstNameEmployee.sendKeys(FirstName);
	}
	
	@FindBy(xpath="//input[@placeholder='Last Name']")
	WebElement txt_lastName;
	
	public void setLastname(String LastName) {
		txt_lastName.sendKeys(LastName);
	}
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	WebElement EmployeeID;
	
	public String captureEmployeeID() {

	    return EmployeeID.getAttribute("value");
	}
	
	@FindBy(xpath="//button[normalize-space()='Save']")
	WebElement Save;
	
	public void clickOnsave() {
		Save.click();
	}
	
	
}
//	@FindBy(xpath="//div[@class='orangehrm-horizontal-padding orangehrm-vertical-padding']//button[@type='submit'][normalize-space()='Save']")
	
//	@FindBy(xpath="(//button[@type='submit'][normalize-space()='Save'])[1]")
//	WebElement Saveemployee;
//	
//	public void clickOnsaveEmployee() {
//		Saveemployee.click();
	//}
	
	
	
	
	
	
	
	
	
	
	

