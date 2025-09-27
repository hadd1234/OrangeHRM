package Pages;

import java.sql.Driver;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AddUser 
{
	WebDriverWait wait;
	Select select;
	public AddUser (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}

	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button") 
	WebElement btnAddUser;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div") 
	WebElement selectRole;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[2]/div/div[2]/div/div/input") 
	WebElement txtEmployeeName;
	
	@FindBy (xpath = "//div[@role='listbox']//div[@class='oxd-autocomplete-option']") 
	WebElement suggestionBox;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div") 
	WebElement selectStatus;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input") 
	WebElement txtUserName;
	
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/input") 
	WebElement txtPassword;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/input") 
	WebElement txtConfirmPassword;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/button[2]") 
	WebElement btnSave;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
	WebElement txtUserNameSrch;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/button[2]")
	WebElement btnSearch;
	
	public void clickAddbutton() 
	{
		wait.until(ExpectedConditions.visibilityOf(btnAddUser));
		btnAddUser.click();
	}
	public void selRole(String role) 
	{
		wait.until(ExpectedConditions.visibilityOf(selectRole));
		selectRole.click();
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
		By.xpath("//div[@role='option']")));		
		for (WebElement option : options)
		{
	        if (option.getText().trim().equalsIgnoreCase(role))
	        {
	            option.click();
	            break;
	        }
		}
				
	}
	public void setEmployeeName(WebDriver driver, String partialName, String fullName) throws TimeoutException, InterruptedException {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	    // Type partial name
	    wait.until(ExpectedConditions.visibilityOf(txtEmployeeName));
	    txtEmployeeName.sendKeys(partialName);
	    System.out.println("Typed: " + partialName);

	    By suggestionLocator = By.xpath("//div[@role='listbox']//div[contains(@class,'oxd-autocomplete-option')]");

	    // Wait for suggestions to appear
		wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionLocator));
		Thread.sleep(2000);

		List<WebElement> suggestions = driver.findElements(suggestionLocator);
		System.out.println("Found " + suggestions.size() + " suggestions.");

		boolean found = false;
		for (WebElement suggestion : suggestions) {
		    System.out.println("Dropdown Option: " + suggestion.getText());
		    if (suggestion.getText().trim().equalsIgnoreCase(fullName.trim())) {
		        suggestion.click();
		        Thread.sleep(2000);
		        found = true;
		        break;
		    }
		}

		if (!found) {
		    throw new NoSuchElementException("No matching employee found: " + fullName);
		}
	}

	public void selStatus(String status) throws InterruptedException 
	{
		wait.until(ExpectedConditions.visibilityOf(selectStatus));
		selectStatus.click();
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
		By.xpath("//div[@role='listbox']//span")));
		System.out.println("Found " + options.size() + " suggestions.");

		for (WebElement option : options)
		{
			System.out.println("Dropdown Option: " + option.getText());
	        if (option.getText().trim().equalsIgnoreCase(status))
	        {
	            option.click();
	            Thread.sleep(2000);
	            break;
	        }
		}
	}
	public void SetUserName(String username) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtUserName));
		txtUserName.sendKeys(username);
	}
	public void setPassword(String password) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtPassword));
		txtPassword.sendKeys(password);		
	}
	public void setConfirmPassword(String confPassword) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtConfirmPassword));
		txtConfirmPassword.sendKeys(confPassword);		
	}
	public void clickSave() 
	{
		wait.until(ExpectedConditions.visibilityOf(btnSave));
		btnSave.click();		
	}
	public boolean isUsernamePresentInGrid(WebDriver driver, String username) throws TimeoutException {
	    try {
	        // Wait and clear the search box
	        wait.until(ExpectedConditions.visibilityOf(txtUserNameSrch));
	        txtUserNameSrch.clear();
	        txtUserNameSrch.sendKeys(username);

	        // Click search
	        wait.until(ExpectedConditions.elementToBeClickable(btnSearch));
	        btnSearch.click();

	        // XPath to check for username in first column of any row
	        String xpath = "//div[@class='oxd-table-body']//div[@role='row']//div[@role='cell'][2]//div[text()='" + username + "']";
	        // Wait for the specific username to appear in grid
	        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        WebElement usernameElement = customWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));

	        if (usernameElement.isDisplayed()) {
	            System.out.println("✅ Username found in grid: " + username);
	            return true;
	        }
	    } catch (Exception e) {
	        System.out.println("❌ Unexpected error while searching username: " + username);
	        e.printStackTrace();
	    }
	    return false;
	}

}
