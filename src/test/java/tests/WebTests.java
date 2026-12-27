package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.DriverFactory;
import pages.HomePage;

import java.time.Duration;

public class WebTests {
    private WebDriver driver;
    private HomePage homePage;
    private WebDriverWait wait;
    private static final String BASE_URL = "https://www.wikipedia.org";

    @BeforeClass
    public void setUp() {
        driver = DriverFactory.getDriver();
        homePage = new HomePage(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @Test(priority = 1, description = "Главная страница открывается и заголовок корректен")
    public void testHomePageTitle() {
        homePage.open(BASE_URL);
        Assert.assertTrue(driver.getTitle().contains("Wikipedia"),
                "Title должен содержать Wikipedia, но был: " + driver.getTitle());
    }

    @Test(priority = 2, description = "Поиск статьи возвращает корректный результат")
    public void testSearchReturnsResults() {
        homePage.open(BASE_URL);
        homePage.enterSearchTerm("Java");
        homePage.clickSearch();
        wait.until(ExpectedConditions.urlContains("Java"));
        Assert.assertTrue(driver.getCurrentUrl().contains("Java"),
                "URL после поиска должен содержать Java, но был: " + driver.getCurrentUrl());
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("java"),
                "Заголовок страницы результатов должен содержать java");
    }

    @Test(priority = 3, description = "Отображение ключевых элементов главной страницы")
    public void testMainElementsDisplayed() {
        homePage.open(BASE_URL);
        Assert.assertTrue(homePage.getHeadingText().toLowerCase().contains("wikipedia"),
                "Заголовок главной страницы должен содержать Wikipedia");
        Assert.assertTrue(homePage.areLanguageLinksDisplayed(),
                "Ссылки на языковые разделы должны отображаться");
        Assert.assertTrue(homePage.getLanguageLinksCount() >= 10,
                "На главной странице должно быть минимум 10 языковых ссылок");
    }

    @Test(priority = 4, description = "Навигация: переход по языковой ссылке открывает нужный раздел")
    public void testLanguageNavigation() {
        homePage.open(BASE_URL);
        By englishLink = By.cssSelector("a[href*='en.wikipedia.org']");
        wait.until(ExpectedConditions.elementToBeClickable(englishLink)).click();
        wait.until(ExpectedConditions.urlContains("en.wikipedia.org"));
        Assert.assertTrue(driver.getCurrentUrl().contains("en.wikipedia.org"),
                "После клика по English должен открыться en.wikipedia.org");
        Assert.assertTrue(driver.getTitle().contains("Wikipedia"),
                "Заголовок английской Wikipedia должен содержать Wikipedia");
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}