package Pages;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Menus 
{
	WebDriverWait wait;
	public Menus(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
	WebElement adminMenu;
	
	@FindBy (xpath = "//a[@href='/web/index.php/pim/viewPimModule']")
	WebElement PIMMenu;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[5]/a/span")
	WebElement recruitmentMenu;
	
		
	@FindBy (xpath = "//a[normalize-space()='']") 
	WebElement leave;
	
	public void clickAddUser() 
	{
		wait.until(ExpectedConditions.visibilityOf(adminMenu));
		adminMenu.click();
	}
	public void clickPIMMenu() 
	{
		wait.until(ExpectedConditions.visibilityOf(PIMMenu));
		PIMMenu.click();
	}
	public void clickRecruitmentMenu() 
	{
		wait.until(ExpectedConditions.visibilityOf(recruitmentMenu));
		recruitmentMenu.click();
	}
	
}
