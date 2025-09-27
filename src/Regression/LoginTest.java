package Regression;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Pages.Login;
import Utils.ExcelUtils;
import Utils.Init;
import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTest extends Init
{
	public static WebDriver driver;
	@Test(dataProvider = "Login")
    public void doLogin(String username, String password)
    {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Login login = new Login(driver);
        login.setUserName(username);
        login.setPssword(password);
        login.clickLogin();

      }

	
	@DataProvider(name = "Login")
	public Object[][] getData() 
	{
		
		String excelPath = projectPath+"/Excel/Login.xlsx";
		ExcelUtils excel = new ExcelUtils(excelPath, "Sheet1");
		Object data[][] = excel.testData(excelPath, "Sheet1");
		return data;
	}
	
	

}
