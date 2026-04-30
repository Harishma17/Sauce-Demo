package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_Page {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a") WebElement remove_button_verify;
	@FindBy(xpath="//*[@id=\"continue-shopping\"]") WebElement continue_shop_btn;
	@FindBy(xpath="/html/body/div/div/div/div[2]/div/div[2]/button[2]") WebElement checkout_btn;
	
	public Cart_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public boolean remove_button_check()
	{
		return remove_button_verify.isDisplayed();
	}
	
	public boolean continue_shopping_button()
	{
		return continue_shop_btn.isDisplayed();
	}
	
	public void checkout_click()
	{
		checkout_btn.click();
	}
	

}
