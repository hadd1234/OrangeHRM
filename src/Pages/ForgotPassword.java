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

public class ForgotPassword 
{
	WebDriverWait wait;
	public ForgotPassword(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy (name = "username")
	WebElement userName;
	
	@FindBy (xpath = "/html/body/div/div[1]/div[1]/div/form/div[2]/button[2]")
	WebElement btnResetPassword;
	
	public void setUserName(String name) 
	{
		wait.until(ExpectedConditions.visibilityOf(userName));
		userName.sendKeys(name);		
	}
	public void clickReset() 
	{
		wait.until(ExpectedConditions.visibilityOf(btnResetPassword));
		btnResetPassword.click();
	}
}
