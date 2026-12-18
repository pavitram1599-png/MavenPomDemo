package mavendemo;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DemoBlazeDemo 
{
	WebDriver driver;
	
	@BeforeTest
	public void url()
	{
		driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html#");
		driver.manage().window().maximize();
		
	}
	
	@Test(priority=1)
	public void verifyUrl() 
	{
		String exp ="https://www.demoblaze.com/index.html#";
		String act = driver.getCurrentUrl();
		Assert.assertEquals(act, exp);
		
		
	}
	
	@Test(priority=2)
	public void login() throws InterruptedException  
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys("Pavithra15");
		
		driver.findElement(By.id("loginpassword")).sendKeys("Pavi@15");

		driver.findElement(By.xpath("//button[@onclick='logIn()']")).click();
		    
		String welcome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser"))).getText();
		Assert.assertTrue(welcome.contains("Pavithra15"));
		
		
	}
	
	@Test(priority=3)
	public void cart() 
	{
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href='prod.html?idp_=8'])[1]"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@onclick='addToCart(8)']"))).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		String alertMsg = alert.getText();
		System.out.println(alertMsg);
		Assert.assertTrue(alertMsg.contains("Product added."));
		alert.accept();
		//driver.navigate().back();
		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@href=\"prod.html?idp_=15\"])[1]"))).click();
		
	
	}
	
	
	@AfterTest
	public void quit() 
	{
		//driver.quit();
	}
	
	
}
