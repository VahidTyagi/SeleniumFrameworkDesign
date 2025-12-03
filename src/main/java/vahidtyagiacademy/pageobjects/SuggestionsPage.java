package vahidtyagiacademy.pageobjects;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SuggestionsPage {

    WebDriver driver;

    public SuggestionsPage(WebDriver driver) {
        this.driver = driver;
    }

    By laptopUnder10k = By.xpath("//div[contains(@class,'YGcVZO') and .//span[text()='laptop'] and contains(.,'under 10000')]/ancestor::a");

    public void clickLaptopUnder10K() {
        driver.findElement(laptopUnder10k).click();
    }
}

