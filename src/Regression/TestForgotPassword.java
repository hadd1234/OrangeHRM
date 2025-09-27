package Regression;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import Pages.ForgotPassword;
import Pages.Login;

public class TestForgotPassword 
{
	public static WebDriver driver;
	@Test
	public void forgotPasswordTest() throws InterruptedException 
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		Login login = new Login(driver);
		login.clickForgotPassword();
		
		ForgotPassword forgotpassword = new ForgotPassword(driver);
		forgotpassword.setUserName("Admin");
		forgotpassword.clickReset();
	}
	
	@AfterTest
	public void clear()
	{
	
		driver.quit();
		driver.close();
	}
}
