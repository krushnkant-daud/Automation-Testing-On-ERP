package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
    
public class ERP_Login {
	
	  WebDriver driver;

	    // Constructor
	    public ERP_Login(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    
	    @FindBy (xpath = "//input[@type='text']") WebElement username;
	    @FindBy (xpath = "//input[@type='password']") WebElement password;
	    @FindBy (xpath = "//button[normalize-space()='Login']") WebElement login_btn;
	    
	    
	    public void loginmethod() throws InterruptedException {
	    	
	    	Thread.sleep(5000);
	    	username.sendKeys("Shiv");
	    	Thread.sleep(2000);
	    	password.sendKeys("Shiv@123");
	    	Thread.sleep(2000);
	    	login_btn.click();
	    	Thread.sleep(5000);
	    	String url = driver.getCurrentUrl();
	    	Assert.assertEquals(url, "http://3.90.162.233/dashboard");
	    	
	    }

}
