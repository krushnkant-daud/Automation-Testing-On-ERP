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

public class Inventory {
	
	  WebDriver driver;

	    // Constructor
	    public Inventory(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    @FindBy (xpath = "//input[@type='text']") WebElement username;
	    @FindBy (xpath = "//input[@type='password']") WebElement password;
	    @FindBy (xpath = "//button[normalize-space()='Login']") WebElement login_btn;
	    @FindBy (xpath = "//a[@routerlink='/inventory']") WebElement inventory;
	    @FindBy (xpath = "//a[normalize-space()='Add Product']") WebElement add_product;
	    @FindBy (xpath = "//input[@formcontrolname='supplierId']") WebElement supplierid;
	    @FindBy (xpath = "//input[@formcontrolname='name']") WebElement name;
	    @FindBy (xpath = "//input[@formcontrolname='barcode']") WebElement barcode;
	    @FindBy (xpath = "//input[@formcontrolname='category']") WebElement catageory;
	    @FindBy (xpath = "//input[@placeholder='Enter Price ₹']") WebElement price;
	    @FindBy (xpath = "//input[@formcontrolname='minStockLevel']") WebElement stock;
	    @FindBy (xpath = "//input[@placeholder='YYYY-MM-DD']") WebElement expirydate;
	    @FindBy (xpath = "//input[@formcontrolname='batchNumber']") WebElement batchnumber;
	    @FindBy (xpath = "//button[normalize-space()='Add Product']") WebElement product_added;
	    
	    
	    
	    public void inventorymethod() throws InterruptedException {
	    	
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
	    	    wait.until(ExpectedConditions.alertIsPresent());  // Wait until alert appears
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
	    	add_product.click();
	    	Thread.sleep(3000);
	    	supplierid.sendKeys("8897");
	    	Thread.sleep(1000);
	    	name.sendKeys("Harshal");
	    	Thread.sleep(1000);
	    	barcode.sendKeys("97");
	    	Thread.sleep(1000);
	    	catageory.sendKeys("Electonics");
	    	Thread.sleep(1000);
	    	price.sendKeys("700");
	    	Thread.sleep(1000);
	    	stock.sendKeys("3");
	    	Thread.sleep(1000);
	    	
	    	JavascriptExecutor js = (JavascriptExecutor) driver;
	    	js.executeScript("arguments[0].value='2022-12-07';", expirydate);
	    	
	    	Thread.sleep(1000);
	    	batchnumber.sendKeys("103");
	    	Thread.sleep(3000);
	    	String text = product_added.getText();
	    	System.out.println(text);
	    	Thread.sleep(4000);
	    	Assert.assertEquals(text, "Add Product");
	    	Thread.sleep(3000);
	    	
	    	Thread.sleep(500); // half-second delay
	    	js.executeScript("arguments[0].click();", product_added);
	    	
	    	Thread.sleep(5000);
	    	
	    	
	    }

}
