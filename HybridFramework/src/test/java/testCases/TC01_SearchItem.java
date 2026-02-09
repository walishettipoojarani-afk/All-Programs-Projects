package testCases;

import org.testng.annotations.Test;

import pageObject.HomePage;
import testBase.BaseTest;

public class TC01_SearchItem extends BaseTest
{
	@Test
	public void TC01_SearchItem_Iphone() throws InterruptedException
	{
		HomePage HP = new HomePage(driver);
		HP.searchTxtBox_SendKeys("Iphone");
		HP.searchSbmtBtn_Click();
		Thread.sleep(2000);
	}
}
