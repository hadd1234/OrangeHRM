package Pages;

import java.awt.AWTException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import Utils.FileBrowse;

public class Recruitment 
{
	WebDriverWait wait;
	FileBrowse upload = new FileBrowse();
	Wait<WebDriver> fluentwait;
	public Recruitment (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		fluentwait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(10))
				.pollingEvery(Duration.ofSeconds(1))
				.ignoring(NoSuchElementException.class);
	}
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")
	WebElement btnAdd;
	
	@FindBy (name = "firstName")
	WebElement txtFirstName;
	
	@FindBy (name = "middleName")
	WebElement txtMiddleName;
	
	@FindBy (name = "lastName")
	WebElement txtLastName;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div/div/div[2]/div/div")
	WebElement selVacancy;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[4]/div/div/div/div/div[2]/div/div[1]")
	WebElement btnBrowse;
	
	@FindBy (xpath = "//i[contains(@class, 'oxd-icon') and contains(@class, 'bi-upload') and contains(@class, 'oxd-file-input-icon')]")
	WebElement btnupload;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div[1]/div/div[2]/input")
	WebElement txtEmail;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div[2]/div/div[2]/input")
	WebElement txtContactNo;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[5]/div/div[1]/div/div[2]/input")
	WebElement txtKeyWords;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[5]/div/div[2]/div/div[2]/div/div/input")
	WebElement btnDateOfApplication;
	
	@FindBy (xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[6]/div/div/div/div[2]/textarea")
	WebElement txtNote;
	
	@FindBy (xpath = "//span[contains(@class, 'oxd-checkbox-input') and contains(@class, 'oxd-checkbox-input--active')]")
	WebElement chkboxConsent;
	
	@FindBy (xpath = "//button[normalize-space()='Save']")
	WebElement btnSave;
	
	@FindBy (xpath = "//div[@class='oxd-table-body']//descendant::div")
	WebElement dataTable;
		
	public void clickAddRecruitmentbtn()
	{
		wait.until(ExpectedConditions.visibilityOf(btnAdd));
		btnAdd.click();
	}
	public void setFirstName(String name)
	{
		wait.until(ExpectedConditions.visibilityOf(txtFirstName));
		//fluentwait.until(ExpectedConditions.visibilityOf(txtFirstName)); 
		txtFirstName.sendKeys(name);
	}
	public void setMiddleName(String mname)
	{
		wait.until(ExpectedConditions.visibilityOf(txtMiddleName));
		txtMiddleName.sendKeys(mname);
	}
	public void setLastName(String lname)
	{
		wait.until(ExpectedConditions.visibilityOf(txtLastName));
		txtLastName.sendKeys(lname);
	}
	public void selVacancy(String vacancy) throws InterruptedException
	{
		wait.until(ExpectedConditions.visibilityOf(selVacancy));
		selVacancy.click();
		List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy
				(By.xpath("//div[@role='listbox']//div[@class='oxd-select-option']")));
		for(WebElement option : options)
		{
			System.out.println(option.getText());
			if(option.getText().trim().equalsIgnoreCase(vacancy.trim()))
			{
				Thread.sleep(2000);
				option.click();
				Thread.sleep(2000);
				break;				
			}
		}
		
	}
	public void uploadFile(String fiePath) throws AWTException 
	{
		upload.browsefile(btnBrowse, fiePath);
	}
	public void selDateOfApplication(WebDriver driver, String selDate) throws InterruptedException 
	{
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
	    LocalDate targetDate = LocalDate.parse(selDate, formatter);

	    int targetYear = targetDate.getYear();
	    int targetMonth = targetDate.getMonthValue();
	    String day = String.valueOf(targetDate.getDayOfMonth());

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	      

	    // Open the calendar
	    btnDateOfApplication.click();

	    // Wait until calendar is visible
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[@class='oxd-calendar-selector-year-selected']")));

	    // Navigate to the correct month/year
	    while (true) {
	        String displayedYearStr = driver.findElement(By.xpath("//div[@class='oxd-calendar-selector-year-selected']")).getText().trim();
	        String displayedMonthStr = driver.findElement(By.xpath("//div[@class='oxd-calendar-selector-month-selected']")).getText().trim();

	        int displayedYear = Integer.parseInt(displayedYearStr);
	        int displayedMonth = Month.valueOf(displayedMonthStr.toUpperCase()).getValue();

	        if (displayedYear == targetYear && displayedMonth == targetMonth) {
	            break;
	        }

	        String arrowXPath;
	        if (displayedYear > targetYear || (displayedYear == targetYear && displayedMonth > targetMonth)) {
	            arrowXPath = "//button[contains(@class,'oxd-icon-button') and ./i[contains(@class,'bi-chevron-left')]]";
	        } else {
	            arrowXPath = "//button[contains(@class,'oxd-icon-button') and ./i[contains(@class,'bi-chevron-right')]]";
	        }

	        WebElement arrowBtn = driver.findElement(By.xpath(arrowXPath));
	        JavascriptExecutor js1 = (JavascriptExecutor) driver;
	        js1.executeScript("arguments[0].click();", arrowBtn);

	        Thread.sleep(500); // Let the calendar update before next loop
	    }
	    // Select the date
	    wait.until(ExpectedConditions.elementToBeClickable(
	        By.xpath("//div[@class='oxd-calendar-date' and text()='" + day + "']"))).click();
	}

	public void setEamil(String mail)
	{
		wait.until(ExpectedConditions.visibilityOf(txtEmail));
		txtEmail.sendKeys(mail);
	}
	
	public void setContactNo(String contactno) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtContactNo));
		txtContactNo.sendKeys(contactno);
	}
	
	public void setKeywords(String keywords)
	{
		wait.until(ExpectedConditions.visibilityOf(txtKeyWords));
		txtKeyWords.sendKeys(keywords);
	}
	
	public void serNotes(String notes) 
	{
		wait.until(ExpectedConditions.visibilityOf(txtNote));
		txtNote.sendKeys(notes);
	}
	
	public void clickConsnt() 
	{
		wait.until(ExpectedConditions.visibilityOf(chkboxConsent));
		chkboxConsent.click();
	}
	
	public void clickbtnSave() throws InterruptedException 
	{
		wait.until(ExpectedConditions.visibilityOf(btnSave));
		btnSave.click();
		Thread.sleep(5000);
	}
	
	public void isnamepresentinGrid(WebDriver driver, String name) 
	{
		wait.until(ExpectedConditions.visibilityOf(dataTable));
		if (driver.findElement(By.xpath("//div[contains(text(),'"+name+"')]")).isDisplayed())
		{
			System.out.println(name+" is present in the grid");
		}
		else
		{
			System.out.println(name+" is not present in the grid");
		}
	}
	
	public void deleteName(WebDriver driver, String name)
	{
		driver.findElement(By.xpath("//div[contains(text(),'"+name+"')]//following::button[2]")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Yes, Delete']")).click();
	}
	
	
	
}
