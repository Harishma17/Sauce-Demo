package Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base_Class.Base_Class;

public class Checkout_Test extends Base_Class
{

	@Test(priority=13)
	public void text_check()
	{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String actual_title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"header_container\"]/div[2]"))).getText();
        String expected_title = "Checkout: Your Information";
        System.out.println("Actual Title: " + actual_title);
	}
	
	@Test(priority=14)
	public void checkout_values()
	{
		Checkout.checkout_details("Hari", "Hari@321", "1245");
	}
	
	@Test(priority=15)
	public void continue_finish()
	{
		Checkout.continue_finish();
	}
}
