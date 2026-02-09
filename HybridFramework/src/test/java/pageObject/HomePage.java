package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HomePage extends BasePage
{
	//constructor
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	@FindBy(id="twotabsearchtextbox") WebElement searchTxtBox;
	@FindBy(how=How.ID,using="nav-search-submit-button") WebElement searchSbmtBtn;
	
	//actionMethods
	public void searchTxtBox_SendKeys(String SearchItem)
	{
		searchTxtBox.sendKeys(SearchItem);
	}
	public void searchSbmtBtn_Click()
	{
		searchSbmtBtn.click();
	}
}
