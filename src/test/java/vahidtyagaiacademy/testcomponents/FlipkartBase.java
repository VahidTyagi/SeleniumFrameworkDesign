package vahidtyagaiacademy.testcomponents;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartBase {


		
		public WebDriver driver;

	    public void initializeBrowser() {
	    	System.out.println("Launch Flipkart Application");
	    
	        System.setProperty("webdriver.chrome.driver", "C:/driver/chromedriver.exe");
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    }

	    public void quitBrowser() {
	        driver.quit();
		
		
		

	}

}
