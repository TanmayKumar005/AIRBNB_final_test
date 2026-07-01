package tests;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class TC09_FooterLinksPresenceTest extends BaseTest {

    @Test(description = "Verify footer section contains navigational links on homepage")
    public void verifyFooterLinksArePresent() {
        List<WebElement> footerLinks = homePage.getFooterLinks();
        Assert.assertTrue(footerLinks.size() > 0, "No footer links found on homepage");
    }
}
