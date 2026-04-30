package Base_Class;


import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Pages.Cart_Page;
import Pages.Checkout_Page;
import Pages.Home_Page;
import Pages.Login_Page;

public class Base_Class {
    public static WebDriver driver;
    public Login_Page LoginPage;
    public Home_Page HomePage;
    public Cart_Page CartPage;
    public Checkout_Page Checkout;
    
 // creation of reference of reports
    public static ExtentSparkReporter reporter;
    public static ExtentTest test;
    public static ExtentReports extent;
    
    @BeforeTest
    public void open_browser()
    {
    	reporter = new ExtentSparkReporter("./Reports/myreport1.html");
    	reporter.config().setDocumentTitle("Automationtesting");
    	reporter.config().setReportName("Functionaltest");
    	reporter.config().setTheme(Theme.DARK);
    	
    	extent = new ExtentReports();
    	extent.attachReporter(reporter);
    	extent.setSystemInfo("hostname", "localhost");
    	extent.setSystemInfo("os", "windows10");
    	extent.setSystemInfo("tester_name", "abc");
    	extent.setSystemInfo("Browser name", "Chrome");
    	
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
    }
    
    @BeforeMethod
    public void mthd(Method m)
    {
    	//object creation of each page
    LoginPage = new Login_Page(driver);
    HomePage = new Home_Page(driver);
    CartPage = new Cart_Page(driver);
    Checkout = new Checkout_Page(driver);
    
    test = extent.createTest(m.getName());
    }
    
	
    @AfterTest
    public void tearDown() 
    {
        extent.flush();
    }
    
    @AfterMethod
    public void browserclose(ITestResult result)
    {
    	if(result.getStatus()==ITestResult.FAILURE)
    	{
    		test.log(Status.FAIL, "test case failed"+ result.getName());
    		test.log(Status.FAIL, "test case failed"+ result.getThrowable());
    	}
    	else if(result.getStatus()==ITestResult.SKIP)
    	{
    		test.log(Status.SKIP, "test case skipped"+ result.getName());
    	}
    	else if(result.getStatus()==ITestResult.SUCCESS)
    	{
    		test.log(Status.PASS, "test case skipped"+ result.getName());
    	}
    }
    
    public static String screenshotMethod(WebDriver driver, String screenshot_name) throws IOException
    {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        String destination = "./Screenshot/" + screenshot_name + ".jpg";
        FileHandler.copy(src, new File(destination));
        return destination;
    }

}
