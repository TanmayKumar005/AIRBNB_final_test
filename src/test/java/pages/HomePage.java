package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class HomePage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By logo = By.xpath("//a[@aria-label='Airbnb homepage']");
    private By searchTabButton = By.xpath("//button[@data-testid='structured-search-input-field-query']");
    private By destinationInput = By.id("bigsearch-query-location-input");
    private By destinationSuggestions = By.xpath("//div[@id='bigsearch-query-location-typeahead-popover']//div[@role='option']");
    private By checkInTab = By.xpath("//div[@data-testid='structured-search-input-field-split-dates-0']");
    private By checkOutTab = By.xpath("//div[@data-testid='structured-search-input-field-split-dates-1']");
    private By guestsTab = By.xpath("//button[@data-testid='structured-search-input-field-guests-button']");
    private By adultsIncrementButton = By.xpath("//button[@data-testid='stepper-adults-increase-button']");
    private By searchButton = By.xpath("//button[@data-testid='structured-search-input-search-button']");
    private By loginSignupButton = By.xpath("//button[@data-testid='main-nav-header-login-button' or .='Log in']");
    private By globalNavSearchTrigger = By.xpath("//button[@data-testid='little-search']");
    private By languageButton = By.xpath("//button[@aria-label='Choose a language and region']");
    private By categoryFilters = By.xpath("//div[@data-testid='category-scroller']//div[@role='tab']");
    private By footerLinks = By.xpath("//footer//a");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void open(String url) {
        driver.get(url);
    }

    public boolean isLogoDisplayed() {
        return waitUtils.waitForVisibility(logo).isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void clickSearchTab() {
        waitUtils.waitForClickability(searchTabButton).click();
    }

    public void enterDestination(String destination) {
        WebElement input = waitUtils.waitForVisibility(destinationInput);
        input.clear();
        input.sendKeys(destination);
    }

    public List<WebElement> getDestinationSuggestions() {
        waitUtils.waitForElementsPresent(destinationSuggestions);
        return driver.findElements(destinationSuggestions);
    }

    public void selectFirstSuggestion() {
        List<WebElement> suggestions = getDestinationSuggestions();
        if (!suggestions.isEmpty()) {
            suggestions.get(0).click();
        }
    }

    public void clickGuestsTab() {
        waitUtils.waitForClickability(guestsTab).click();
    }

    public void incrementAdults(int times) {
        WebElement button = waitUtils.waitForClickability(adultsIncrementButton);
        for (int i = 0; i < times; i++) {
            button.click();
        }
    }

    public void clickSearchButton() {
        waitUtils.waitForClickability(searchButton).click();
    }

    public boolean isLoginButtonDisplayed() {
        return waitUtils.waitForVisibility(loginSignupButton).isDisplayed();
    }

    public void clickLoginButton() {
        waitUtils.waitForClickability(loginSignupButton).click();
    }

    public void clickLanguageButton() {
        waitUtils.waitForClickability(languageButton).click();
    }

    public List<WebElement> getCategoryFilters() {
        waitUtils.waitForElementsPresent(categoryFilters);
        return driver.findElements(categoryFilters);
    }

    public void clickCategoryByIndex(int index) {
        List<WebElement> filters = getCategoryFilters();
        if (index < filters.size()) {
            filters.get(index).click();
        }
    }

    public List<WebElement> getFooterLinks() {
        return driver.findElements(footerLinks);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
