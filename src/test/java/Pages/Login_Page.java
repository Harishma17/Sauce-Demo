package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"user-name\"]") WebElement SD_Username;
	@FindBy(xpath="//*[@id=\"password\"]") WebElement SD_Password;
	
	@FindBy(xpath="//*[@id=\"login-button\"]") WebElement SD_Login_Button;
	
	public Login_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	public void title_verification()
	{
		driver.getTitle();
	}
	
	
	public void login(String username, String password)
	{
		SD_Username.clear();
		SD_Username.sendKeys(username);
		SD_Password.clear();
		SD_Password.sendKeys(password);
	}
	
	
	public void login_button()
	{
		SD_Login_Button.click();
	}

}
