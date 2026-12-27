# Автоматизированное тестирование веб- и мобильных приложений

## Стек
- Java 26
- Maven 3.9.16
- Selenium 4.25.0
- TestNG 7.10.2
- WebDriverManager 6.3.4
- Appium Java Client 9.3.0

## Структура
- src/test/java/pages — Page Object веб
- src/test/java/tests — веб-тесты
- src/test/java/mobile/pages — Page Object mobile
- src/test/java/mobile/tests — мобильные тесты

## Запуск веб-тестов
cd C:\Users\Elizium\Projects\automation-homework
mvn test -Dtest=WebTests

Покрытые сценарии: заголовок, поиск, отображение элементов, навигация English.

## Запуск мобильных тестов
Требуется Appium Server + Android-эмулятор/устройство + APK Wikipedia.
Команда: mvn test -Dtest=WikipediaMobileTests

## Примечание
Рабочий ПК без прав администратора. Веб-тесты проходят (4 сценария). Мобильные тесты реализованы (3 сценария), но требуют эмулятор.