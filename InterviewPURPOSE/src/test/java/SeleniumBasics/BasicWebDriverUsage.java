package SeleniumBasics;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasicWebDriverUsage {

	public static void main(String[] args) throws InterruptedException
	{
//		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://admin-demo.nopcommerce.com/login?returnUrl=%2Fadmin%2F");
		WebElement search = driver.findElement(By.className("email"));
		search.clear();
		search.sendKeys("poiuytr@asdfg.com");
		
		String t = search.getText();
		System.out.println("Get Text value : " + t);
		
		String text = search.getAttribute("value");
		System.out.println("Get Attribute value : " + text);
		
		String tex = search.getDomAttribute("value");
		System.out.println("Get dom attribute value : " + tex);
		System.out.println(driver.getPageSource());
	}

}
