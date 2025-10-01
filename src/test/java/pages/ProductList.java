package pages;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class ProductList {

	WebDriver driver;

	// Constructor
	public ProductList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@type='text']")
	WebElement username;
	@FindBy(xpath = "//input[@type='password']")
	WebElement password;
	@FindBy(xpath = "//button[normalize-space()='Login']")
	WebElement login_btn;
	@FindBy(xpath = "//a[@routerlink='/inventory']")
	WebElement inventory;
	@FindBy (xpath = "//a[normalize-space()='Product List']") WebElement productlist;
	@FindBy (xpath = "//td[@title='krushnkant']") WebElement name;
	
	
	public void productlistmethod() throws InterruptedException {

		Thread.sleep(5000);
		username.sendKeys("Shiv");
		Thread.sleep(2000);
		password.sendKeys("Shiv@123");
		Thread.sleep(2000);
		login_btn.click();
		Thread.sleep(8000);
//	    	String url = driver.getCurrentUrl();
//	    	Assert.assertEquals(url, "http://3.90.162.233/dashboard");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		try {
			wait.until(ExpectedConditions.alertIsPresent()); // Wait until alert appears
			Alert alert = driver.switchTo().alert();
			System.out.println("Alert Text: " + alert.getText());
			alert.accept(); // or alert.dismiss();
			System.out.println("Alert accepted successfully.");
		} catch (org.openqa.selenium.TimeoutException e) {
			System.out.println("No alert appeared within the timeout.");
		}

		Thread.sleep(3000);
		inventory.click();
		Thread.sleep(5000);
		productlist.click();
		Thread.sleep(4000);
		String textname = name.getText();
		Assert.assertEquals(textname, "krushnkant");
		Thread.sleep(5000);
	}
}
