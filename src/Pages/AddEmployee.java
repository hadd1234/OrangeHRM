package Pages;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddEmployee 
{
	WebDriverWait wait;
	public AddEmployee(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")
	WebElement btnAdd;
	
	@FindBy (name = "firstName")
	WebElement txtfirstName;
	
	@FindBy (name = "middleName")
	WebElement txtmiddleName;
	
	@FindBy (name = "lastName")
	WebElement txtlastName;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
	WebElement txtEmployeeID;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/button[2]")
	WebElement btnSave;
	
	public void clickbtnAdd() 
	{
		wait.until(ExpectedConditions.visibilityOf(btnAdd));
		btnAdd.click();
	}
	public void setFirstName(String firstName)
	{
		wait.until(ExpectedConditions.visibilityOf(txtfirstName));
		txtfirstName.sendKeys(firstName);
	}
	public void setMiddleName(String middleName)
	{
		wait.until(ExpectedConditions.visibilityOf(txtmiddleName));
		txtmiddleName.sendKeys(middleName);
	}
	public void setLastName(String lastName) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtlastName));
		txtlastName.sendKeys(lastName);
	}
	public void setEmployeeID(String employeeID) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtEmployeeID));
		txtEmployeeID.click();
		txtEmployeeID.clear();
		txtEmployeeID.sendKeys(employeeID);
	}
	public void clickbtnSave() 
	{
		wait.until(ExpectedConditions.visibilityOf(btnSave));
		btnSave.click();
	}
	
	
	
}
