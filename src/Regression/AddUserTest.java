package Regression;

import java.io.IOException;
import java.lang.System.Logger;
import java.util.concurrent.TimeoutException;
//import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import Pages.AddUser;
import Pages.Menus;
import Utils.ExcelUtils;
import Utils.Init;
import Utils.ScreenShot;

public class AddUserTest extends Init 
{
	int dataset =0;
	org.apache.logging.log4j.Logger log = org.apache.logging.log4j.LogManager.getLogger(AddUserTest.class);
	@Test(dataProvider = "AddUser")
	public void addUser(String Role, String EmployeeName_PartailText, String EmployeeName_FullText, String Status, 
			String UserName, String Password, String ConfirmPassword) throws TimeoutException, InterruptedException, IOException
	{
		++dataset;
		log.info("===== Starting AddUser test for dataset #{} =====", dataset);
		Menus menu = new Menus(driver);
		AddUser addUser = new AddUser(driver);
		ScreenShot screenshot = new ScreenShot();
		test = extent.createTest("Add User Test: Dataset#"+dataset+" | "+Role+" | "+EmployeeName_PartailText+" | "+EmployeeName_FullText+
				" | "+Status+" | "+UserName+" | "+Password+" | "+ConfirmPassword);
		log.debug("Extent test created");
		menu.clickAddUser();
		test.info("AddUser left menu clicked");
		log.info("Clicked AddUser menu");
		addUser.clickAddbutton();
		test.info("AddUser button clicked");
		log.info("Clicked Add button");
		addUser.selRole(Role);
		test.info("Role seleted in drop down");
		log.info("Role selected: {}", Role);
		addUser.setEmployeeName(driver, EmployeeName_PartailText, EmployeeName_FullText);
		test.info("EmployeeName seleted in autocomplete drop down");
		log.info("Employee selected: {}", EmployeeName_FullText);
		addUser.selStatus(Status);
		test.info("Status seleted in drop down");
		addUser.SetUserName(UserName);
		test.info("User name entered");
		addUser.setPassword(Password);
		test.info("Password entered");
		addUser.setConfirmPassword(ConfirmPassword);
		test.info("ConfirmPassword entered");
		log.info("All fields filled");
		addUser.clickSave();
		test.info("Save button is clicked");
		if (addUser.isUsernamePresentInGrid(driver, UserName))
		{
			test.info("Pass: "+UserName+" is added sucessfully.");
			log.info("✅ Test Passed: User '{}' added successfully", UserName);
			String path = screenshot.captureScreenshot(driver, "pass screenshot_"+dataset);
			test.pass("Test Pass", MediaEntityBuilder.createScreenCaptureFromPath(path).build());
		}
		else
		{
			test.info("Fail: "+UserName+" is not added.");
			log.error("❌ Test Failed: User '{}' was not added", UserName);
			String path = screenshot.captureScreenshot(driver, "fail_screenshot_"+dataset);
			test.fail("Test Failed", MediaEntityBuilder.createScreenCaptureFromPath(path).build());
		}
	}
	
	@DataProvider(name = "AddUser")
	public Object[][] getData() 
	{
		
		String excelPath = projectPath+"/Excel/AddUser.xlsx";
		ExcelUtils excel = new ExcelUtils(excelPath, "Sheet1");
		Object data[][] = excel.testData(excelPath, "Sheet1");
		return data;
	}
	
	
	
	@AfterTest
	public void clear()
	{
		extent.flush();
		driver.quit();
		
	}

}
