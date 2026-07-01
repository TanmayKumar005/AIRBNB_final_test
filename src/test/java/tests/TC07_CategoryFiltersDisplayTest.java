package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TC07_CategoryFiltersDisplayTest extends BaseTest {

    @Test(description = "Verify category filter tabs are displayed on homepage and are clickable")
    public void verifyCategoryFiltersAreDisplayed() {
        List<WebElement> categories = homePage.getCategoryFilters();
        Assert.assertTrue(categories.size() > 0, "No category filter tabs found on homepage");

        WebElement firstCategory = categories.get(0);
        Assert.assertTrue(firstCategory.isDisplayed(), "First category filter is not visible");
        Assert.assertTrue(firstCategory.isEnabled(), "First category filter is not clickable");
    }
}
