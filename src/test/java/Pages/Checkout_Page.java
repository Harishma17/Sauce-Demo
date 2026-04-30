package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkout_Page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"first-name\"]") WebElement First_Name;
	@FindBy(xpath="//*[@id=\"last-name\"]") WebElement Last_Name;
	@FindBy(xpath="//*[@id=\"postal-code\"]") WebElement Postal_Code;
	
	@FindBy(xpath="//*[@id=\"continue\"]") WebElement Continue_btn;
	@FindBy(xpath="//*[@id=\"finish\"]") WebElement finish_btn;
	
	public Checkout_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void checkout_details(String Firstname, String Lastname, String code)
	{
		First_Name.sendKeys(Firstname);
		Last_Name.sendKeys(Lastname);
		Postal_Code.sendKeys(code);
	}
	
	public void continue_finish()
	{
		Continue_btn.click();
		finish_btn.click();
	}
}
