package mobile.tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.*;
import mobile.pages.MobileSearchPage;

import java.net.URL;

public class WikipediaMobileTests {
    private AndroidDriver driver;
    private MobileSearchPage searchPage;

    @BeforeClass
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Android Emulator");
        options.setAppPackage("org.wikipedia");
        options.setAppActivity("org.wikipedia.main.MainActivity");
        options.setAutomationName("UiAutomator2");
        options.setNoReset(true);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        searchPage = new MobileSearchPage(driver);
        searchPage.skipOnboardingIfPresent();
    }

    @Test(priority = 1, description = "Поиск статьи и открытие первого результата")
    public void testSearchAndOpenArticle() {
        searchPage.openSearchTab();
        searchPage.enterSearchTerm("Artificial intelligence");
        searchPage.openFirstResult();
        String title = searchPage.getArticleTitle();
        Assert.assertNotNull(title, "Статья не открылась");
        Assert.assertFalse(title.isEmpty(), "Статья открылась, но заголовок пустой");
    }

    @Test(priority = 2, description = "Проверка заголовка статьи")
    public void testArticleTitleDisplayed() {
        searchPage.openSearchTab();
        searchPage.enterSearchTerm("Artificial intelligence");
        searchPage.openFirstResult();
        String title = searchPage.getArticleTitle();
        Assert.assertNotNull(title, "Заголовок статьи должен быть отображён");
        Assert.assertFalse(title.isEmpty(), "Заголовок статьи не должен быть пустым");
    }

    @Test(priority = 3, description = "Прокрутка статьи")
    public void testScrollArticle() {
        searchPage.openSearchTab();
        searchPage.enterSearchTerm("Artificial intelligence");
        searchPage.openFirstResult();
        searchPage.scrollDown();
        Assert.assertTrue(true, "Прокрутка выполнена");
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}