package vahidtyagi.tests;



import vahidtyagaiacademy.testcomponents.FlipkartBase;
import vahidtyagiacademy.pageobjects.FlipkartHomePage;
import vahidtyagiacademy.pageobjects.SuggestionsPage;


public class FlipkartTest extends FlipkartBase {

    public static void main(String[] args) {

        FlipkartTest test = new FlipkartTest();
        test.initializeBrowser();

        test.driver.get("https://www.flipkart.com/");

        FlipkartHomePage home = new FlipkartHomePage(test.driver);
        SuggestionsPage suggestion = new SuggestionsPage(test.driver);

        home.enterSearch("laptop");
        suggestion.clickLaptopUnder10K();

        test.quitBrowser();
    }
}

