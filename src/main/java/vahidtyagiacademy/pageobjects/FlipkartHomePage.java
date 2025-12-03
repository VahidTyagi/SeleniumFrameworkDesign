package vahidtyagiacademy.pageobjects;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FlipkartHomePage {

    WebDriver driver;

    public FlipkartHomePage(WebDriver driver) {
        this.driver = driver;
    }

    By searchBox = By.cssSelector("input.Pke_EE");

    public void enterSearch(String product) {
        driver.findElement(searchBox).sendKeys(product);
    }
}
