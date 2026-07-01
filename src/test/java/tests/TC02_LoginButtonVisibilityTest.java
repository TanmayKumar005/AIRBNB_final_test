package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC02_LoginButtonVisibilityTest extends BaseTest {

    @Test(description = "Verify Login/Signup button is visible and clickable on homepage")
    public void verifyLoginButtonIsVisible() {
        Assert.assertTrue(homePage.isLoginButtonDisplayed(), "Login button is not visible on homepage");
    }
}
