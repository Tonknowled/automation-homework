package mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MobileSearchPage {
    private AndroidDriver driver;
    private WebDriverWait wait;

    public MobileSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private void tapAt(int x, int y) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ofMillis(0),
                        PointerInput.Origin.viewport(), x, y))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(List.of(tap));
    }

    public void skipOnboardingIfPresent() {
        try {
            WebElement skip = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button")));
            skip.click();
        } catch (Exception ignored) {}
    }

    public void openSearchTab() {
        try { driver.navigate().back(); } catch (Exception ignored) {}
        try { driver.activateApp("org.wikipedia"); } catch (Exception ignored) {}
        try {
            driver.executeScript("mobile: startActivity", java.util.Map.of(
                "appPackage", "org.wikipedia",
                "appActivity", "org.wikipedia.search.SearchActivity"));
        } catch (Exception e) {
            tapAt(540, 2280);
        }
        try {
            driver.findElement(AppiumBy.id("org.wikipedia:id/closeButton")).click();
        } catch (Exception ignored) {}
    }

    public void enterSearchTerm(String term) {
        WebElement input;
        try {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("org.wikipedia:id/search_src_text")));
        } catch (Exception e) {
            input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.className("android.widget.EditText")));
        }
        input.click();
        input.sendKeys(term);
    }

    public void openFirstResult() {
        WebElement result = null;
        try {
            result = wait.until(ExpectedConditions.elementToBeClickable(
                AppiumBy.id("org.wikipedia:id/page_list_item_title")));
        } catch (Exception e) {
            List<WebElement> texts = driver.findElements(AppiumBy.className("android.widget.TextView"));
            for (WebElement t : texts) {
                if (!t.getText().trim().isEmpty()) { result = t; break; }
            }
        }
        if (result != null) {
            result.click();
        }
    }

    public String getArticleTitle() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                AppiumBy.id("org.wikipedia:id/view_page_title_text"))).getText();
        } catch (Exception e) {
            try {
                return wait.until(ExpectedConditions.visibilityOfElementLocated(
                    AppiumBy.id("org.wikipedia:id/page_title"))).getText();
            } catch (Exception e2) {
                List<WebElement> texts = driver.findElements(AppiumBy.className("android.widget.TextView"));
                for (WebElement t : texts) {
                    if (!t.getText().trim().isEmpty()) {
                        return t.getText();
                    }
                }
                return "";
            }
        }
    }

    public void scrollDown() {
        driver.executeScript("mobile: scrollGesture", java.util.Map.of(
            "left", 540, "top", 1200, "width", 1, "height", 800, "direction", "down", "percent", 0.75, "speed", 4000));
    }
}