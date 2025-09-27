package Utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot 
{
	public String captureScreenshot(WebDriver driver, String screenshotName) {
	    try {
	        TakesScreenshot ts = (TakesScreenshot) driver;
	        File src = ts.getScreenshotAs(OutputType.FILE);
	        String timeStamp =new SimpleDateFormat("_YYYYDDMM_hhmmss").format(new Date());
	        String path = System.getProperty("user.dir") + "/screenshots/" + screenshotName +"_"+timeStamp+ ".png";
	        File dest = new File(path);
	        FileUtils.copyFile(src, dest);
	        return path;
	    } catch (IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}
	
}
