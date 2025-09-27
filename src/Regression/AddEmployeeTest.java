package Regression;

import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentTest;

import Pages.AddEmployee;
import Pages.Menus;
import Utils.ExcelUtils;
import Utils.Init;

public class AddEmployeeTest extends Init
{
		
	@Test(dataProvider = "AddEmployee")
	public void addEmployee(String FirstName, String MiddleName, String LastName)
	{
		Menus menu = new Menus(driver);
		AddEmployee addEmp = new AddEmployee(driver);
		test = extent.createTest("Add Employee test:"+FirstName+" | "+MiddleName+" | "+LastName);
		menu.clickPIMMenu();
		test.info("PIM menu is clicked");
		addEmp.clickbtnAdd();
		test.info("Add button is clicked");
		addEmp.setFirstName(FirstName);
		test.info("FirstName is entered");
		addEmp.setMiddleName(MiddleName);
		test.info("Middle name is entered");
		addEmp.setLastName(LastName);
		test.info("LastName is entered");
		//addEmp.setEmployeeID("1110023");
		addEmp.clickbtnSave();
		
	}
	
	@DataProvider(name = "AddEmployee")
	public Object[][] getData() 
	{
		
		String excelPath = projectPath+"/Excel/AddEmployee.xlsx";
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
