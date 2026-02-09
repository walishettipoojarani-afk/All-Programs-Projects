package SeleniumBasics;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDowns
{

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	//Select DropDown	
		//WebElement SelectDD = driver.findElement(By.id("dropdown-class-example"));
		//Select select = new Select(SelectDD);
		//select.selectByIndex(1); //option1 is in 1st index
		//select.selectByIndex(0); //select is in 0th index
		//select.selectByValue("option2");
		//select.selectByVisibleText("Option3");
		
	//Suggestive DropDown
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("autocomplete")).sendKeys("ind");
		List<WebElement> options = driver.findElements(By.xpath("//ul[@id='ui-id-1']//li"));
		for(WebElement value : options)
		{
			String text = value.getText();
			if(text.equalsIgnoreCase("India"))
			{
				value.click();
			}
		}
	}

}
