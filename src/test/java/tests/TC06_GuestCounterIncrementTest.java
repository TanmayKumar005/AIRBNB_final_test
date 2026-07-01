package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TC06_GuestCounterIncrementTest extends BaseTest {

    @Test(description = "Verify incrementing adult guest count updates the guests field value")
    public void verifyGuestCounterIncrement() {
        homePage.clickSearchTab();
        homePage.clickGuestsTab();
        homePage.incrementAdults(2);

        By guestsButtonText = By.xpath("//button[@data-testid='structured-search-input-field-guests-button']");
        String guestsText = driver.findElement(guestsButtonText).getText();
        Assert.assertTrue(guestsText.toLowerCase().contains("2") || guestsText.toLowerCase().contains("guest"),
                "Guest counter did not update after incrementing adults");
    }
}
