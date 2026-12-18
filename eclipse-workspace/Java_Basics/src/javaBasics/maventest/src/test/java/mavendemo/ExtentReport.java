package mavendemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReport {
	
	WebDriver driver;
	
	ExtentSparkReporter report;
	ExtentReports extent;
	ExtentTest test;
	
	@BeforeTest
	public void report()
	{
		report = new ExtentSparkReporter("./Report/myreport.html");
		report.config().setDocumentTitle("Automation Testing");
		report.config().setReportName("Functional Testing");
		report.config().setTheme(Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(report);
		
		extent.setSystemInfo("Hostname", "Local host");
		extent.setSystemInfo("os", "Windows");
		extent.setSystemInfo("Tester", "Pavya");
		extent.setSystemInfo("Browser", "Chrome");
		
		driver = new ChromeDriver();
		driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void url()
	{
		test = extent.createTest("URL Verification");
		String exp = "https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php" ;
		String act = driver.getCurrentUrl();
		Assert.assertEquals(act, exp);
	}
	
	@Test
	public void logo()
	{
		test = extent.createTest("Logo Verification");
		driver.findElement(By.xpath("(//img[@class='img-fluid'])[1]")).isDisplayed();
		System.out.println("Logo displayed");
		
	}
	
	@AfterMethod
	public void browserClose(ITestResult result)
	{
		if(result.getStatus()== ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "Test Passed" + " " + result.getName());
		}
		else if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "Test Failed" + " " + result.getName());
			test.log(Status.FAIL, "Test Failed" + " " + result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "Test Skipped" + " " + result.getName());
			test.log(Status.SKIP, "Test Skipped" + " " + result.getThrowable());
			
		}
		

}

	@AfterTest
    public void closeBrowser() 
	{

         extent.flush();
      
         driver.quit();
         

}
}
