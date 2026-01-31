# Автоматизированные тесты для Wikipedia

Автоматизированные тесты для веб-сайта и мобильного приложения Wikipedia, разработанные в соответствии с техническим заданием.

## Содержание
- [Технологии](#технологии)
- [Структура проекта](#структура-проекта)
- [Установка и запуск](#установка-и-запуск)
- [Тестовые сценарии](#тестовые-сценарии)
- [Конфигурация](#конфигурация)
- [Частые вопросы](#частые-вопросы)

## Технологии

### Основные технологии
- Java 17 - основной язык программирования
- Maven - система сборки

### Веб-тестирование
- Selenium 4.40.0 - автоматизация веб-браузеров
- TestNG 7.8.0 - фреймворк для тестирования
- WebDriverManager 6.3.3 - автоматическая загрузка драйверов

### Мобильное тестирование
- Appium 10.0.0 - автоматизация мобильных приложений
- UiAutomator2 - драйвер для Android

## Структура проекта

```
src/test/java/com/tima/sftests/
├── config/
│   └── TestConfig.java              # Загрузка конфигурации
├── web/
│   ├── drivers/
│   │   └── WebDriverSetup.java      # Инициализация WebDriver
│   ├── pages/
│   │   ├── BaseWebPage.java         # Базовый класс страниц
│   │   ├── HomePage.java            # Главная страница
│   │   ├── SearchPage.java          # Страница поиска
│   │   └── ArticlePage.java         # Страница статьи
│   └── tests/
│       └── WebsiteTests.java        # Веб-тесты (4 сценария)
└── mobile/
    ├── drivers/
    │   └── AppiumDriverSetup.java   # Инициализация Appium
    ├── pages/
    │   ├── BaseMobilePage.java      # Базовый класс мобильных страниц
    │   └── AppMainPage.java         # Главный экран приложения
    └── tests/
        └── MobileAppTests.java      # Мобильные тесты (3 сценария)
```

## Установка и запуск

### Предварительные требования
- Java 17 или выше
- Maven 3.6+
- Chrome или Firefox браузер

### Клонирование проекта
```bash
git clone https://github.com/MarulMarlou/test-automation-skillbox.git
cd test-automation-skillbox
```

### Установка зависимостей
```bash
mvn clean compile
```

## Запуск тестов

### Веб-тесты (работают без дополнительной настройки)
```bash
# Запуск всех веб-тестов
mvn test -DsuiteXmlFile=testng-web.xml
```

### Мобильные тесты (требуют настройки окружения)
```bash
mvn test -DsuiteXmlFile=testng-mobile.xml
```

## Настройка окружения для мобильных тестов

### 1. Установка Appium
```bash
# Требуется Node.js
npm install -g appium
```

### 2. Запуск Appium сервера
```bash
# В отдельном терминале
appium
```

### 3. Настройка Android эмулятора
1. Установите Android Studio
2. Создайте виртуальное устройство через AVD Manager
3. Запустите эмулятор

### 4. Установка Wikipedia на эмулятор
```bash
# Скачайте APK с официального источника
adb install wikipedia.apk
```

## Тестовые сценарии

### Веб-тесты (4 сценария)
1. testPageLoads - Проверка загрузки главной страницы
2. testSearchWorks - Тестирование функции поиска
3. testOpenArticle - Открытие статьи из результатов поиска
4. testNavigation - Проверка навигации по сайту

### Мобильные тесты (3 сценария)
1. testAppLaunches - Проверка запуска приложения
2. testSearchInApp - Поиск статьи в приложении
3. testOpenArticle - Открытие и проверка статьи

## Конфигурация

Файл `src/test/resources/config.properties`:

```properties
# Веб-тесты
website.url=https://www.wikipedia.org
browser=chrome
headless=false
timeout=10

# Мобильные тесты
appium.server=http://localhost:4723
app.package=org.wikipedia
app.activity=org.wikipedia.main.MainActivity
device.name=emulator-5554
```

### Настройка браузера
```properties
# Доступные значения: chrome, firefox
browser=chrome

# Запуск в headless режиме (без GUI)
headless=false
```

## Отчеты о тестировании

После запуска тестов отчеты доступны в:
```
target/surefire-reports/       # XML отчеты
target/surefire-reports.html   # HTML отчет
```

Для генерации подробного отчета:
```bash
mvn surefire-report:report
# Открыть: target/site/surefire-report.html
```

## Частые вопросы

### Вопрос: Веб-тесты не запускаются
Ответ:
1. Проверьте установку Chrome/Firefox
2. Убедитесь в наличии интернет-соединения
3. Запустите с другим браузером: `-Dbrowser=firefox`

### Вопрос: Мобильные тесты падают с ошибкой подключения
Ответ:
1. Убедитесь, что Appium сервер запущен: `http://localhost:4723/status`
2. Проверьте, что эмулятор запущен: `adb devices`
3. Убедитесь, что Wikipedia установлена на эмуляторе

### Вопрос: Как изменить устройство для тестирования?
Ответ:
1. Получите список устройств: `adb devices`
2. Обновите `device.name` в `config.properties`
3. Пример: `device.name=emulator-5556`
