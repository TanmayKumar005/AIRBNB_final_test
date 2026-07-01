package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchResultsPage;

public class TC05_ValidDestinationSearchTest extends BaseTest {

    @Test(description = "Verify searching with a valid destination returns listing results")
    public void verifySearchReturnsResults() {
        homePage.clickSearchTab();
        homePage.enterDestination("New York");
        homePage.selectFirstSuggestion();
        homePage.clickSearchButton();

        SearchResultsPage resultsPage = new SearchResultsPage(driver);
        int listingCount = resultsPage.getListingCount();
        Assert.assertTrue(listingCount > 0, "No listings were returned for a valid destination search");
        Assert.assertTrue(resultsPage.getCurrentUrl().contains("s/"), "URL does not indicate navigation to search results page");
    }
}
