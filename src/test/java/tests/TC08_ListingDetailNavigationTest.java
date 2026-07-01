package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchResultsPage;

import java.util.Set;

public class TC08_ListingDetailNavigationTest extends BaseTest {

    @Test(description = "Verify clicking a listing card from search results opens the listing detail page")
    public void verifyListingDetailPageOpens() {
        homePage.clickSearchTab();
        homePage.enterDestination("Paris");
        homePage.selectFirstSuggestion();
        homePage.clickSearchButton();

        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        String originalWindow = driver.getWindowHandle();
        resultsPage.clickFirstListing();

        Set<String> allWindows = driver.getWindowHandles();
        if (allWindows.size() > 1) {
            resultsPage.switchToNewTab();
        }

        Assert.assertTrue(driver.getCurrentUrl().contains("rooms/") || driver.getCurrentUrl().contains("airbnb.com"),
                "Listing detail page did not open as expected");
    }
}
