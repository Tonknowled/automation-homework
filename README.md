\# Автоматизированное тестирование веб- и мобильных приложений



Учебный проект: автотесты для сайта wikipedia.org (Selenium + TestNG) и Android-приложения Wikipedia (Appium + TestNG) на Java с Maven.



\## Стек



\- Java 17, Maven 3.9.16

\- Selenium WebDriver 4.25.0, TestNG 7.10.2, WebDriverManager 6.3.4 (автоматическая загрузка драйвера Chrome)

\- Appium Java Client 9.3.0, автоматизация UiAutomator2



\## Структура проекта



\- `src/test/java/pages` — Page Object веб-тестов (HomePage, DriverFactory)

\- `src/test/java/tests` — веб-тесты (WebTests)

\- `src/test/java/mobile/pages` — Page Object мобильных тестов (MobileSearchPage)

\- `src/test/java/mobile/tests` — мобильные тесты (WikipediaMobileTests)

\- `pom.xml` — зависимости Maven

\- `testng.xml` — конфигурация TestNG



\## Покрытые сценарии



\### Веб-тесты (сайт: wikipedia.org)



1\. Проверка заголовка главной страницы

2\. Поиск по сайту и проверка результатов

3\. Проверка отображения ключевых элементов страницы

4\. Навигация: переход по пункту меню открывает нужную страницу



\### Мобильные тесты (приложение Wikipedia)



1\. Поиск статьи по запросу «Artificial intelligence» и открытие первого результата

2\. Проверка заголовка открытой статьи (не пустой, отображается)

3\. Прокрутка статьи жестом `mobile: scrollGesture`



\## Требуемое окружение



\- JDK 11+ (проверено на Java 17), Maven

\- Google Chrome для веб-тестов (драйвер ставится автоматически через WebDriverManager)

\- Для мобильных тестов:

&#x20; - Node.js и Appium Server 2.x: `npm install -g appium`, затем `appium` (порт по умолчанию 4723)

&#x20; - Android SDK и запущенный эмулятор (проверено: экран 1080x2400, API 37)

&#x20; - Установленное приложение Wikipedia (appPackage `org.wikipedia`), можно установить из Play Market на эмуляторе



\## Запуск веб-тестов



```powershell

mvn test -Dtest=WebTests



