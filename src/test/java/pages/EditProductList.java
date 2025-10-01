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

public class EditProductList {

	WebDriver driver;

	// Constructor
	public EditProductList(WebDriver driver) {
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
	@FindBy(xpath = "//a[normalize-space()='Product List']")
	WebElement productlist;
	@FindBy (xpath = "//button[@class='edit-btn'][1]") WebElement edit;
	@FindBy (xpath = "//input[@formcontrolname='name']") WebElement soap;
	@FindBy (xpath = "//button[contains(text(),'💾 Save')]") WebElement save;
	
	
	public void editproductlistmethod() throws InterruptedException {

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
		edit.click();
		Thread.sleep(4000);
		soap.clear();
		soap.sendKeys("Soap 2");
		Thread.sleep(5000);
		save.click();
		Thread.sleep(5000);
		Alert alerttext = driver.switchTo().alert();
		Thread.sleep(5000);
		String text = alerttext.getText();
		Thread.sleep(5000);
		System.out.println(text);
		Assert.assertEquals(text, "✅ Product updated successfully!");
		alerttext.accept();
	}
}
