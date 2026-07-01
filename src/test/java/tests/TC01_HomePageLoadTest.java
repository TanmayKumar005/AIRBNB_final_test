package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC01_HomePageLoadTest extends BaseTest {

    @Test(description = "Verify Airbnb homepage loads successfully with logo visible")
    public void verifyHomePageLoadsSuccessfully() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Airbnb logo is not displayed on homepage");
        String title = homePage.getPageTitle();
        Assert.assertTrue(title.toLowerCase().contains("airbnb"), "Page title does not contain 'Airbnb'");
        String currentUrl = homePage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("airbnb.com"), "Current URL does not belong to airbnb.com domain");
    }
}
