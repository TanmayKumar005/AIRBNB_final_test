package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class SearchResultsPage {

    private WebDriver driver;
    private WaitUtils waitUtils;

    private By listingCards = By.xpath("//div[@itemprop='itemListElement']");
    private By listingTitles = By.xpath("//div[@itemprop='itemListElement']//span[contains(@class,'t1jojoys')]");
    private By priceElements = By.xpath("//div[@itemprop='itemListElement']//span[contains(text(),'₹') or contains(text(),'$')]");
    private By mapToggleButton = By.xpath("//button[@aria-label='Show map' or @aria-label='Hide map']");
    private By filterButton = By.xpath("//button[@data-testid='category-bar-filter-button']");
    private By resultsHeading = By.xpath("//h1 | //div[contains(@class,'results-heading')]");
    private By sortByButton = By.xpath("//button[contains(@aria-label,'Sort')]");
    private By noResultsMessage = By.xpath("//div[contains(text(),'No exact matches') or contains(text(),'no results')]");

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public List<WebElement> getListingCards() {
        waitUtils.waitForElementsPresent(listingCards);
        return driver.findElements(listingCards);
    }

    public int getListingCount() {
        return getListingCards().size();
    }

    public void clickFirstListing() {
        List<WebElement> cards = getListingCards();
        if (!cards.isEmpty()) {
            cards.get(0).click();
        }
    }

    public List<WebElement> getPriceElements() {
        return driver.findElements(priceElements);
    }

    public boolean isMapToggleDisplayed() {
        return waitUtils.waitForVisibility(mapToggleButton).isDisplayed();
    }

    public void clickMapToggle() {
        waitUtils.waitForClickability(mapToggleButton).click();
    }

    public void clickFilterButton() {
        waitUtils.waitForClickability(filterButton).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isNoResultsMessageDisplayed() {
        try {
            return driver.findElement(noResultsMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void switchToNewTab() {
        List<String> tabs = List.copyOf(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }
}
