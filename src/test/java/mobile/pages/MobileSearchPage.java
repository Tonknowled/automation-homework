package mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MobileSearchPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    private final AppiumBy searchTab = (AppiumBy) AppiumBy.id("org.wikipedia:id/nav_tab_search");
    private final AppiumBy searchInput = (AppiumBy) AppiumBy.id("org.wikipedia:id/search_src_text");
    private final AppiumBy firstResult = (AppiumBy) AppiumBy.id("org.wikipedia:id/page_list_item_title");
    private final AppiumBy articleTitle = (AppiumBy) AppiumBy.id("org.wikipedia:id/view_page_title_text");
    private final AppiumBy skipButton = (AppiumBy) AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button");

    public MobileSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void skipOnboardingIfPresent() {
        try {
            WebElement skip = wait.until(ExpectedConditions.elementToBeClickable(skipButton));
            skip.click();
        } catch (Exception ignored) {
        }
    }

    public void openSearchTab() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
    }

    public void enterSearchTerm(String term) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(term);
    }

    public void openFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResult)).click();
    }

    public String getArticleTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(articleTitle)).getText();
    }
}