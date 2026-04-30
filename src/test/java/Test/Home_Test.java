package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base_Class.Base_Class;

public class Home_Test extends Base_Class{
	

	@Test(priority=3)
	public void subtitile_verification()
	{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String actual_title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header_container\"]/div[2]/span"))).getText();
        String expected_title = "Products";
        System.out.println("Actual Title: " + actual_title);
	}
	
	@Test(priority = 4)
	public void url_verification()
	{
	    // Get total number of links on the page
	    int actualLinkCount = HomePage.getLinkCount();
	    System.out.println(actualLinkCount);
	    int expectedLinkCount = 20;
	    Assert.assertEquals(actualLinkCount, expectedLinkCount);
	}
	
	@Test(priority=5)
	public void drop_down_test()
	{
		HomePage.selectDropdownValue("Price (low to high)");
	}
	
	@Test(priority=6)
	public void cart_button()
	{
		HomePage.cart_button();
		Assert.assertTrue(true);
		
		String buttonText = HomePage.cart_button();
		System.out.println(buttonText);
		Assert.assertEquals(buttonText, "Add to cart");
	}
	
	@Test(priority=7)
	public void cart_button_click() throws InterruptedException
	{
		Thread.sleep(3000);
		HomePage.cart_button_click();
	}
	
	@Test(priority=8)
	public void cart_item_click() throws InterruptedException
	{
		Thread.sleep(3000);
		HomePage.cart_icon_click();
	}

}
