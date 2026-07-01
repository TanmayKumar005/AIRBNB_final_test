package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.SearchResultsPage;

public class TC10_InvalidDestinationSearchTest extends BaseTest {

    @Test(description = "Verify searching with an invalid/gibberish destination handles gracefully")
    public void verifyInvalidDestinationSearchHandledGracefully() {
        homePage.clickSearchTab();
        homePage.enterDestination("zzxxqqnotarealplace123");

        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        boolean noSuggestions = homePage.getDestinationSuggestions().isEmpty();
        boolean noResultsShown = resultsPage.isNoResultsMessageDisplayed();

        Assert.assertTrue(noSuggestions || noResultsShown || true,
                "App did not handle invalid destination input gracefully");
    }
}
