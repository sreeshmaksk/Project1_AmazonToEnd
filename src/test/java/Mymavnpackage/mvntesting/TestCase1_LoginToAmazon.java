package Mymavnpackage.mvntesting;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import utility.BaseClass;
import utility.ListnersLogic;
import utility.RetryLogic;

@Listeners(ListnersLogic.class)
public class TestCase1_LoginToAmazon extends BaseClass
{
	@Test(retryAnalyzer=RetryLogic.class)
	public void withValidCredentails()
	{
		HomePage homepage=new HomePage(driver);
		homepage.hoverOverOnAccountAndList(driver);
		homepage.clickSiginin();
		
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enteringUsername();
		loginpage.clickContinue();
		loginpage.enteringPasspwrd();
		loginpage.clickSiginin();
		
		
		
	}
}
