package Test;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Base_Class.Base_Class;
import utility.ExcelUtils;

public class Login_Test extends Base_Class{
	
	@Test(priority=1)
	public void title_verification()
	{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String actual_title = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div/div[1]"))).getText();
        String expected_title = "Swag Labs";
        System.out.println("Actual Title: " + actual_title);
	}
	
	@Test(priority=2)
	public void login()
	{
		LoginPage.login("standard_user", "secret_sauce");
		LoginPage.login_button();
	}
	
	@DataProvider(name = "Login_Data")
	public static Object[][] getData() throws Exception
	{
		String File_path = "C:/Users/My PC/OneDrive/Desktop/SELENIUM/Username_Password.xlsx";
		return ExcelUtils.getTestData(File_path, "Sheet1");
	}
	
	@Test(priority=0, dataProvider = "Login_Data")
	public void login(String Username, String Password)
	{		
		LoginPage.login(Username, Password);
		LoginPage.login_button();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("inventory"));
		
		String current_url = driver.getCurrentUrl();
		String Expect_url = "https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(current_url, Expect_url);
	}
	

}
