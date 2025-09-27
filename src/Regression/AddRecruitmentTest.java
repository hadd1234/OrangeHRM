package Regression;

import java.awt.AWTException;
import java.awt.Menu;

import org.testng.annotations.Test;

import Pages.Menus;
import Pages.Recruitment;
import Utils.Init;

public class AddRecruitmentTest extends Init
{
	@Test
	public void addRecruitment() throws InterruptedException, AWTException
	{
		Menus menu = new Menus(driver);
		Recruitment req = new Recruitment(driver);
		String uploadFilePath = "C:\\Users\\Admin\\eclipse-workspace\\OrangeHRMS\\UploadFiles\\QA Lead JD.pdf";
		menu.clickRecruitmentMenu();
		req.clickAddRecruitmentbtn();
		req.setFirstName("Harshad");
		req.setMiddleName("A");
		req.setLastName("Deshpande");
		req.selVacancy("Senior QA Lead");
		req.setEamil("test@test.com");
		req.setContactNo("9852633557");
		req.uploadFile(uploadFilePath);
		req.selDateOfApplication(driver, "2025/05/08");
		req.setKeywords("Testing, Leader");
		req.serNotes("Test NOtes");
		req.clickConsnt();
		req.clickbtnSave();
		menu.clickRecruitmentMenu();
		req.isnamepresentinGrid(driver, "Harshad A Deshpande");
		req.deleteName(driver, "Harshad A Deshpande");
	
	}

}
