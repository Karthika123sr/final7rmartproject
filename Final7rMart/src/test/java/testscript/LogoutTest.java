package testscript;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.LogoutPage;
import utilities.ExcelUtility;

public class LogoutTest extends Base1 
{
	@Test(priority=1)
	public void verifyLogout() throws IOException
	{
		String user=ExcelUtility.readStringData(1, 0, "Sheet1");
		String pin=ExcelUtility.readStringData(1, 1, "Sheet1");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterUserName(user);
		loginpage.enterPassword(pin);
		loginpage.clickSignin();
		
		LogoutPage logoutpage=new LogoutPage(driver);
		logoutpage.clickAdmin();
	    logoutpage.logOut();
//		logoutpage.verifySuccessfullyLoggedOut();
		boolean alert=logoutpage.verifySuccessfullyLoggedOut();
		Assert.assertTrue(alert,"Error occured :Not able to log out");
	}
}