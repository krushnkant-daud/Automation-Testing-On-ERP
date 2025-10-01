package base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class BaseTest {
	
    public static WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.get("http://3.90.162.233/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
    	
    
    
	   public String captureScreenshot(String testName) {
	        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
	        String path = "C:\\Users\\Admin\\eclipse-workspace\\Testing_ERP\\screenshots\\" + testName + "_" + timestamp + ".png";

	        try {
	            File folder = new File("C:\\Users\\Admin\\eclipse-workspace\\Testing_ERP\\screenshots\\");
	            if (!folder.exists()) {
	                folder.mkdirs();
	            }

	            TakesScreenshot ts = (TakesScreenshot) driver;
	            File src = ts.getScreenshotAs(OutputType.FILE);
	            File dest = new File(path);
	            FileUtils.copyFile(src, dest);

	            System.out.println("✅ Screenshot saved at: " + path);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return path;
	    }



}
