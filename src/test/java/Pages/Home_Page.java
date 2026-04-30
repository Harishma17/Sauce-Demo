package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Home_Page {
	
	WebDriver driver;

	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select") WebElement drop_dwon;	
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]") WebElement addtocart_button;
	@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a") WebElement cart_icon;
	
	public Home_Page(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public int getLinkCount()
	{
	    // Finds all tags in the page
	    return driver.findElements(By.tagName("a")).size();
	}
	
	public void selectDropdownValue(String value)
	{
	    Select drop = new Select(drop_dwon);
	    drop.selectByVisibleText(value);
	}
	
	public String cart_button()
	{
		addtocart_button.isEnabled();
		
		String text = addtocart_button.getText();
		return text;
	}
	
	public void cart_button_click()
	{
		addtocart_button.click();
	}
	
	public void cart_icon_click()
	{
		cart_icon.click();
	}
	
	
}
