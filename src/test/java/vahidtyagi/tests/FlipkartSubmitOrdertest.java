//package vahidtyagi.tests;
//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class FlipkartSubmitOrdertest {
//
//	public static void main(String[] args) {
//
//		System.out.println("This is a stand-alone test for Flipkart.");
//		WebDriver driver;
//
////		System.setProperty("webdriver.chrome.driver", "C:/driver/chromedriver.exe");
////		WebDriver driver = new ChromeDriver();
////		driver.manage().window().maximize();
//
//		driver.get("https://www.flipkart.com/");
//
//		// Type laptop in search box
//		driver.findElement(By.cssSelector("input.Pke_EE")).sendKeys("laptop");
//
//		// Wait for suggestion list
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.visibilityOfElementLocated(
//				By.xpath("//ul[contains(@class,'_1sFryS') and contains(@class,'_2x2Mmc')]")));
//
//		// Get all suggestions
//		List<WebElement> suggestions = driver.findElements(
//				By.xpath("//ul[contains(@class,'_1sFryS')]/li//div[contains(@class,'YGcVZO')]"));
//
//		System.out.println("----- Suggestions Found -----");
//
//		for (WebElement ele : suggestions) {
//			System.out.println(ele.getText());
//		}
//
//		System.out.println("----- End of Suggestions -----");
//		
//		
//		
//		// Click on "laptop under 10000"
//		
//		// wait until the specific suggestion's anchor is clickable, then click it
//		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement laptopUnder10k = wait2.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[contains(@class,'YGcVZO') and .//span[text()='laptop'] and contains(.,'under 10000')]/ancestor::a[1]")
//		));
//		laptopUnder10k.click(); // done 
//		
//		// Now get all the products on this search result page
//		
//		WebDriverWait wait3 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait3.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".RG5Slk")));
//		
//		List<WebElement> products = driver.findElements(By.cssSelector(".RG5Slk"));
//		System.out.println("----- Products Found -----");
//		for(WebElement product: products) {
//			System.out.println(product.getText() + "\n");
//		}
//		
//		// Now click on this product "Acer Aspire 3 Intel Celeron Dual Core N4500 - (8 GB/256 GB SSD/Windows 11 Home) A325-45 Thin and Light"
//			
//		WebDriverWait wait4 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement specificProduct = wait4.until(ExpectedConditions.elementToBeClickable(
//		    By.xpath("//div[contains(text(),\"Acer Aspire 3 Intel Celeron Dual Core N4500 - (8 GB/512 GB SSD/Windows 11 Home) A325-45 Thin and Light...\")]")
//		));
//		specificProduct.click(); // done
//		
//		// Switch to new tab
//		for (String handle : driver.getWindowHandles()) {
//			driver.switchTo().window(handle);
//		}
//		// Get the price of the product and text of the product and compare with the previous text
//		WebDriverWait wait5 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement productTitle = wait5.until(ExpectedConditions.visibilityOfElementLocated(
//		    By.cssSelector(".LMizgS")
//		));
//		String productText = driver.findElement(By.cssSelector(".LMizgS")).getText();
//		String productPrice = driver.findElement(By.xpath("//div[@class='hZ3P6w bnqy13']")).getText();
//		
//		System.out.println("Product Title: " + productText);
//		System.out.println("Product Price: " + productPrice);
//		
//		// compare productText with the previous text
//		if(productText.contains("Acer Aspire 3 Intel Celeron Dual Core N4500 - (8 GB/256 GB SSD/Windows 11 Home) A325-45 Thin and Light")) {
//			System.out.println("Product title matches the expected text.");
//		} else {
//			System.out.println("Product title does not match the expected text.");
//		}
//		
//		// click on Add to Cart button
//		driver.findElement(By.xpath("//button[normalize-space()='Add to cart']")).click();
//		System.out.println("Product added to cart.");
//		
//		// click on place order button
//		WebDriverWait wait6 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait6.until(ExpectedConditions.elementToBeClickable(
//		    By.cssSelector(".dSM5Ub.JMrpad")
//		));
//		driver.findElement(By.cssSelector(".dSM5Ub.JMrpad")).click();
//		System.out.println("Proceeded to place order.");
//		
//		// fill the details 
//		WebDriverWait wait7 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait7.until(ExpectedConditions.visibilityOfElementLocated(
//		    By.cssSelector(".XizdcU")
//		));
//		driver.findElement(By.cssSelector(".XizdcU")).click();
//		
//		WebDriverWait wait8 = new WebDriverWait(driver, Duration.ofSeconds(10));
//		wait8.until(ExpectedConditions.visibilityOfElementLocated(
//		    By.cssSelector(".XizdcU")
//		));
//		driver.findElement(By.cssSelector(".XizdcU")).sendKeys("vahidtyagi007@gmail.com");
//		// Mail otp 
//		//driver.findElement(By.cssSelector(".dSM5Ub")).click();
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//		
//
//		//driver.quit();
//	}
//}
