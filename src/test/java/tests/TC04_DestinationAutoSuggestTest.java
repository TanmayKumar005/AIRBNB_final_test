package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TC04_DestinationAutoSuggestTest extends BaseTest {

    @Test(description = "Verify destination search field shows suggestions when typing a location")
    public void verifyDestinationSuggestionsAppear() {
        homePage.clickSearchTab();
        homePage.enterDestination("Goa");
        List<WebElement> suggestions = homePage.getDestinationSuggestions();
        Assert.assertTrue(suggestions.size() > 0, "No destination suggestions appeared for input 'Goa'");
    }
}
