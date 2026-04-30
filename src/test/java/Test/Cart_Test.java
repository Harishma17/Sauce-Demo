package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Base_Class.Base_Class;
import Pages.Cart_Page;

public class Cart_Test extends Base_Class{
	
	
	@Test(priority=9)
	public void cart_button_check() throws InterruptedException
	{
	Thread.sleep(3000);
	CartPage.remove_button_check();
	}

	
	@Test(priority=10)
	public void cart_title_check()
	{
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    String actual_title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header_container\"]/div[2]"))).getText();
	    String expected_title = "Your Cart";
	    System.out.println("Actual Title: " + actual_title);
	}
	
	
	@Test(priority=11)
	public void continue_shopping_btn() throws InterruptedException
	{
		Thread.sleep(3000);
		CartPage.continue_shopping_button();
	}
	
	@Test(priority=12)
	public void checkout_click() throws InterruptedException
	{
		Thread.sleep(3000);
		CartPage.checkout_click();
	}

}
