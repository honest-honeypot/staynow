# qa-staynow — автотести П4 «СтейНау» (JUnit 5 + Selenium WebDriver)

Maven-проєкт команди **Honest Honeypot** зі спринта 4 «Автоматизація». Містить модуль бізнес-логіки
продукту v1 (`src/main`), юніт-тести його правил BL-10 … BL-80, UI-тести demo-застосунку
`https://automationintesting.online` і протоколи запуску.

> Повний опис інкременту спринта — [`../docs/sprint4/README.md`](../docs/sprint4/README.md);
> інструкція збірки і «що показуємо на демо» — у кореневому [`../README.md`](../README.md).

## 1. Вимоги до робочого місця

| Що | Версія | Як перевірити |
|---|---|---|
| JDK | 17 або новіший (проєкт компілюється з `maven.compiler.release=17`) | `mvn -v` → рядок `Java version` |
| Apache Maven | 3.8+ | `mvn -v` |
| Google Chrome або Chromium | актуальна | драйвер завантажує Selenium Manager, окремий `chromedriver` не потрібен |
| Git | будь-яка | `git --version` |

Інтернет потрібен для першого збирання (Maven завантажує залежності в `~/.m2`) і для UI-тестів
(вони відкривають публічний demo-застосунок).

У контейнерному Linux-середовищі (GitHub Codespaces) Chrome не стартує без системних бібліотек:

```bash
sudo apt-get update && sudo apt-get install -y \
  libatk1.0-0t64 libatk-bridge2.0-0t64 libnss3 libnspr4 libdbus-1-3 libx11-xcb1 \
  libxcomposite1 libxdamage1 libxfixes3 libxrandr2 libgbm1 libasound2t64 \
  libatspi2.0-0t64 libgtk-3-0t64 libcups2t64 libdrm2
```

## 2. Запуск

```bash
# юніт-тести бізнес-логіки (тег "ui" виключено в pom.xml)
mvn clean test

# UI-набір Selenium WebDriver (потрібен Chrome; запускається headless)
mvn test -Dgroups=ui -DexcludedGroups=none

# один клас або один метод
mvn test -Dtest=PriceCalculatorTest
mvn test -Dtest=AdminAuthUiTest#validAdminLoginOpensAdminPanel -DexcludedGroups=none
```

Очікуваний результат юніт-набору на модулі **v1**:

```text
Tests run: 66, Failures: 7, Errors: 0, Skipped: 0
BUILD FAILURE
```

`BUILD FAILURE` — очікуваний: сім падінь відповідають п'яти зареєстрованим дефектам модуля
(Issues [#16](https://github.com/honest-honeypot/staynow/issues/16),
[#17](https://github.com/honest-honeypot/staynow/issues/17),
[#18](https://github.com/honest-honeypot/staynow/issues/18),
[#19](https://github.com/honest-honeypot/staynow/issues/19),
[#24](https://github.com/honest-honeypot/staynow/issues/24)). UI-набір проходить повністю: 11 із 11.

Звіти Surefire — у `target/surefire-reports/` (`*.txt` — підсумок за класом, `TEST-*.xml` — повний
перелік із часом і текстом помилок). Протокол запуску — [`docs/surefire-summary.md`](docs/surefire-summary.md).

## 3. Структура

```
qa-staynow/
├── pom.xml                      # JDK 17, JUnit 5.10.2, Selenium 4.21.0, Surefire 3.2.5
├── docs/
│   ├── coverage-matrix.md       # BL-вимога → правило і межі → тести → рецензент
│   ├── ui-scenarios.md          # кейс спринта 3 → кроки, локатори, очікування, тест-метод
│   └── surefire-summary.md      # протокол запуску: команди, статистика, перелік падінь
├── selenium-ide/
│   ├── staynow.side             # два записані сценарії: TC-036, TC-019
│   └── export/                  # Java-чернетки експорту (довідково, поза src — не компілюються)
└── src/
    ├── main/java/ua/kpi/tzyapz/staynow/   # модуль продукту v1: BookingValidator, PriceCalculator, Availability, BookingError
    └── test/java/ua/kpi/tzyapz/staynow/
        ├── BookingValidatorTest.java      # BL-10, BL-20
        ├── PriceCalculatorTest.java       # BL-30, BL-40, BL-50
        ├── AvailabilityTest.java          # BL-60, BL-70
        ├── BoundaryValuesTest.java        # межі BL-10, BL-50, BL-60
        ├── ExampleTest.java               # зразок із виданого модуля
        └── ui/
            ├── AdminAuthUiTest.java       # TC-033, TC-034, TC-036, TC-038
            ├── HomeAndContactUiTest.java  # TC-002, TC-004, TC-012, TC-018, TC-020, TC-021/TC-025, TC-036
            └── WebDriverFactory.java      # Chrome/Firefox, headless, параметри для Codespaces
```

## 4. Автори тестів

| Учасник | Роль у спринті 4 | Тести |
|---|---|---|
| Журавський Владислав | Керівник тестування | `PriceCalculatorTest`: високий сезон (BL-40), знижка за 7 ночей (BL-50) |
| Вориняк Василь | Тест-аналітик | `BookingValidatorTest` (BL-10, BL-20) — 8 методів; у `PriceCalculatorTest` — межі сезонів, правило BL-30, округлення і винятки BL-50; у `AvailabilityTest` — `IllegalStateException` для `book` |
| Оніщук Максим | Інженер з тестування | `AvailabilityTest` — політика скасування BL-60 (7 методів); усі 11 UI-тестів; Selenium IDE; інфраструктура Maven |
| Оліневич Богдан | Скрам-майстер / рецензент | `AvailabilityTest` — доступність номера BL-70 (3 методи); code review всіх тест-класів |
| Валюх Артем | Аудитор-опонент | `BoundaryValuesTest` — межі BL-10, BL-50, BL-60 (3 параметризовані методи); відтворення збірки «з нуля» |

Нормативи для команди з п'яти осіб: ≥20 юніт-тестів (факт — 28 власних), ≥8 UI-сценаріїв (факт — 11),
≥5 дефектів модуля (факт — 5), ≥3 юніт-тести на особу (факт — 3 … 7), 1–2 сценарії Selenium IDE (факт — 2).

## 5. Типові помилки запуску

**`invalid target release: 17`** — Maven бачить старіший JDK. Перевірте `mvn -v` і задайте `JAVA_HOME`:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 17)   # macOS
export JAVA_HOME=/usr/lib/jvm/temurin-17-jdk-amd64  # Linux
```

**`Tests run: 0`** — клас не в `src/test/java`, метод без `@Test` або ім'я класу не закінчується на `Test`.

**UI-тести не запускаються** — тег `ui` виключено за замовчуванням, потрібен `-DexcludedGroups=none`.

**`SessionNotCreatedException` / `Chrome instance exited`** — немає Chrome або системних бібліотек
(розділ 1); кеш драйверів — `~/.cache/selenium`.

**`expected: <120> but was: <120.00>`** — `assertEquals` порівнює `BigDecimal` разом зі шкалою: задавайте
очікуване значення з тією самою шкалою або порівнюйте через `compareTo`.
