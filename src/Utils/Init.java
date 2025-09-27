package Utils;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import Pages.Login;

public class Init 
{
	public static WebDriver driver;
	public static String projectPath = System.getProperty("user.dir");
	public static ExtentReports extent;
	public static ExtentTest test;
	//public static ExtentSparkReporter spark;
	@BeforeClass 
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		extent = ReportManager.createReport();
		//String timeStamp =new SimpleDateFormat("_YYYYDDMM_hhmmss").format(new Date());
	//	spark = new ExtentSparkReporter(projectPath +"_"+timeStamp+"/Online_ReportResults.html");
	//	extent = new ExtentReports();
	//	extent.attachReporter(spark);
	
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        Login login = new Login(driver);
        login.setUserName("Admin");
        login.setPssword("admin123");
        login.clickLogin();

	}
	
	@AfterClass
	public void cleanUp() throws InterruptedException
	{
		Thread.sleep(5000);
		driver.findElement(By.xpath("//p[@class='oxd-userdropdown-name']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[normalize-space()='Logout']")).click();
		Thread.sleep(2000);
		driver.quit();
	}
	
	
	

}
