package Pages;

import java.awt.print.PageFormat;
import java.net.http.WebSocket;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login
{	
	WebDriverWait  wait;
	public Login(WebDriver driver)
	{
		PageFactory.initElements(driver, this); 
	    wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
		
	@FindBy (name = "username")
	WebElement userName;
	
	@FindBy (name = "password")
	WebElement passWord;
	
	@FindBy (xpath = "//button[normalize-space()='Login']")
	WebElement btnLogin;
	
	@FindBy (xpath = "/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[4]/p")
	WebElement forgotPassword;
	
	
	public void setUserName(String username)
	{
		wait.until(ExpectedConditions.visibilityOf(userName));
		userName.sendKeys(username);
	}
	public void setPssword(String password)
	{
		wait.until(ExpectedConditions.visibilityOf(passWord));
		passWord.sendKeys(password);
	}
	public void clickLogin()
	{
		wait.until(ExpectedConditions.visibilityOf(btnLogin));
		btnLogin.click();
	}
	
	public void clickForgotPassword() 
	{
		wait.until(ExpectedConditions.visibilityOf(forgotPassword));
		forgotPassword.click();
	}
}
