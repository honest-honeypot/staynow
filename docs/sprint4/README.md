
# Спринт 4 — Автоматизація тестування StayNow

## 1. Загальна інформація

**Команда:** Honest Honeypot  
**Проєкт:** П4 «СтейНау»  
**Тема спринту:** автоматизація тестування бізнес-логіки та вебінтерфейсу  
**Дата звітних запусків:** 01.12.2026  
**Керівник тестування:** Журавський Владислав

**Мета спринту:** реалізувати автоматизовані тести бізнес-логіки StayNow за допомогою JUnit 5, перевірити вебінтерфейс за допомогою Selenium WebDriver і Selenium IDE, задокументувати результати та зареєструвати дефекти в GitHub Issues.

## 2. Команда та розподіл ролей

| Учасник | Роль |
|---|---|
| Журавський Владислав | Керівник тестування |
| Вориняк Василь | Тест-аналітик |
| Оніщук Максим | Інженер з тестування |
| Оліневич Богдан | Скрам-майстер / рецензент |
| Валюх Артем | Аудитор-опонент |

Основні напрями командної роботи:

- Планування та координація тестування.
- Аналіз бізнес-вимог і побудова матриці покриття.
- Розроблення JUnit-тестів.
- Реалізація Selenium IDE та Selenium WebDriver-сценаріїв.
- Рецензування тестового коду.
- Перевірка відтворюваності запуску.
- Реєстрація дефектів.
- Аналіз результатів Maven Surefire.

## 3. Інструменти та середовище

| Компонент | Використання |
|---|---|
| Java | Компіляція з `release 17` |
| Maven | Збирання проєкту |
| JUnit 5.10.2 | Модульні тести |
| Selenium WebDriver 4.21.0 | Автоматизовані UI-тести |
| Selenium IDE | Запис і зберігання UI-сценаріїв |
| Maven Surefire 3.2.5 | Виконання та звітність |
| GitHub Codespaces | Середовище запуску |
| GitHub Issues | Облік дефектів |
| Chrome 158.0.8127.88 | Браузер для UI-тестів |
| ChromeDriver 158.0.8127.88 | Драйвер браузера |

Під час перевіреного запуску Maven використовував Java 25 з компіляцією проєкту під Java 17.

## 4. Структура автоматизованого тестування

### 4.1. Java-модуль

Основний каталог:

`qa-staynow/`

Вихідний код бізнес-логіки:

```text
qa-staynow/src/main/java/ua/kpi/tzyapz/staynow/
├── Availability.java
├── BookingError.java
├── BookingValidator.java
└── PriceCalculator.java
```

### 4.2. JUnit-тести

```text
qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/
├── AvailabilityTest.java
├── BookingValidatorTest.java
├── BoundaryValuesTest.java
├── ExampleTest.java
└── PriceCalculatorTest.java
```

`BoundaryValuesTest.java` знаходиться безпосередньо в каталозі тестів Maven, тому автоматично виявляється і виконується Surefire.

### 4.3. UI-тести

```text
qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/ui/
├── AdminAuthUiTest.java
├── HomeAndContactUiTest.java
└── WebDriverFactory.java
```

Крім того, зберігається файл Selenium IDE:

`qa-staynow/selenium-ide/staynow.side`

## 5. Покриття тестування

Модульне тестування спрямоване на перевірку бізнес-вимог BL-10 — BL-70, зокрема:

- Валідація дат заїзду та виїзду.
- Перевірка дозволеної тривалості проживання.
- Обчислення сезонної вартості.
- Визначення вихідних ночей.
- Застосування знижок і націнок.
- Перевірка перетинів бронювань.
- Розрахунок штрафів за скасування.
- Перевірка граничних значень.

Детальне зіставлення вимог із тестами наведено у [матриці покриття](../../qa-staynow/docs/coverage-matrix.md).

Для UI-тестування перевіряються:

- Відображення елементів сторінки авторизації адміністратора.
- Успішна та неуспішна авторизація.
- Завершення адміністративної сесії.
- Навігація головною сторінкою.
- Картки номерів.
- Переходи до бронювання.
- Форма зворотного зв'язку.
- Перевірка мінімальних і некоректних значень полів.

Деталі — у [документі UI-сценаріїв](../../qa-staynow/docs/ui-scenarios.md).

## 6. Виконання JUnit-тестів

Команда з кореня репозиторію:

```bash
cd qa-staynow
mvn clean test
```

За замовчуванням тести з тегом `ui` виключені конфігурацією `pom.xml`.

### Результати за класами

| Клас | Tests | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| `AvailabilityTest` | 18 | 16 | 2 | 0 | 0 |
| `BookingValidatorTest` | 15 | 13 | 2 | 0 | 0 |
| `BoundaryValuesTest` | 9 | 7 | 2 | 0 | 0 |
| `ExampleTest` | 2 | 2 | 0 | 0 |
| `PriceCalculatorTest` | 3 | 2 | 1 | 0 | 0 |
| **Разом** | **47** | **40** | **7** | **0** | **0** |

Підсумок Maven:

```text
Tests run: 47, Failures: 7, Errors: 0, Skipped: 0
BUILD FAILURE
```

**Час завершення:** 01.12.2026, 09:46:39 UTC.

Сім невдалих тестових виконань відповідають п'яти різним дефектам.

Після перенесення `BoundaryValuesTest.java` було додано дев'ять виконань: сім успішних і два невдалих.

## 7. Виконання Selenium WebDriver

Команда:

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

### Результати за класами

| Клас | Tests | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| `AdminAuthUiTest` | 4 | 4 | 0 | 0 | 0 |
| `HomeAndContactUiTest` | 7 | 7 | 0 | 0 | 0 |
| **Разом** | **11** | **11** | **0** | **0** | **0** |

Підсумок Maven:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

**Час завершення:** 01.12.2026, 09:10:24 UTC.

Усі 11 UI-тестів успішно пройшли.

## 7а. Норматив і фактичний результат

| Норматив (команда з 5 осіб, §6 методички) | План | Факт |
|---|---|---|
| Юніт-тестів JUnit 5 (параметризований метод = один тест) | ≥20 | **28** власних тест-методів (30 разом із виданим `ExampleTest`) |
| UI-сценаріїв Selenium WebDriver | ≥8 | **11** |
| Дефектів модуля зі звітом і падаючим тестом | ≥5 | **5** — Issues #16, #17, #18, #19, #24 |
| Юніт-тестів на кожного учасника | ≥3 | **3 … 7** (див. «Автори тестів» у кореневому README) |
| Сценаріїв, записаних у Selenium IDE | 1–2 | **2** — TC-036 і TC-019 |
| Рівнів severity серед звітів | — | Major (4), Minor (1) |

## 8. Загальна статистика

| Набір | Усього | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| JUnit 5 | 47 | 40 | 7 | 0 | 0 |
| Selenium WebDriver | 11 | 11 | 0 | 0 | 0 |
| **Разом** | **58** | **51** | **7** | **0** | **0** |

Зведена статистика є сумою двох окремих запусків Maven, а не результатом одного спільного запуску.

**Склад набору після правок за рев'ю чернетки (03.12.2026):** додано межі сезонів BL-40, винятки BL-50
і BL-70, тест округлення BL-50; тест правила BL-30 переписано за SRS-1.1. Набір — 30 тест-методів і
66 виконань Surefire, очікувано 7 падінь (5 дефектів); UI-набір без змін — 11 тест-методів. Розкладка за
класами — у [surefire-summary.md](../../qa-staynow/docs/surefire-summary.md), розділ 13.

## 9. Виявлені дефекти

### 9.1. Падіння JUnit-тестів

| Issue | Вимога | Тест | Опис | Severity · Priority |
|---|---|---|---|---|
| [#24](https://github.com/honest-honeypot/staynow/issues/24) | BL-50 | `PriceCalculatorTest.nightPriceRoundsHalfUpToKopecks` | `nightPrice` округлює `DOWN` замість `HALF_UP` | Minor · P3 |
| [#16](https://github.com/honest-honeypot/staynow/issues/16) | BL-70 | `AvailabilityTest.roomIsAvailableWhenPreviousCheckOutEqualsNewCheckIn` | Номер вважається недоступним у день зміни гостей | Major · P2 |
| [#17](https://github.com/honest-honeypot/staynow/issues/17) | BL-10 | `BookingValidatorTest.nightsBoundariesValidation` | Бронювання рівно на 30 ночей відхиляється | Major · P2 |
| [#18](https://github.com/honest-honeypot/staynow/issues/18) | BL-10 | `BookingValidatorTest.checkInInPastWithFutureCheckOutReturnsError` | Минула дата заїзду приймається | Major · P2 |
| [#19](https://github.com/honest-honeypot/staynow/issues/19) | BL-60 | `AvailabilityTest.cancellationFeeFreeAtSevenOrMoreDays` | За скасування рівно за 7 днів утримується штраф | Major · P2 |

### 9.2. Додаткові падіння BoundaryValuesTest

Після перенесення `BoundaryValuesTest.java` до Maven-каталогу виявлено ще два падіння.

**Перше падіння:**

`BoundaryValuesTest.bookingDateBoundariesAreValidated`

При `today=2026-06-10` та `checkIn=2026-06-09` валідатор не повернув очікувану помилку.

Це додаткове підтвердження [Issue #18](https://github.com/honest-honeypot/staynow/issues/18).

**Друге падіння:**

`BoundaryValuesTest.cancellationFeeBoundariesAreValidated`

За скасування рівно за 7 днів очікувався штраф `0.00`, фактично отримано `500.00`.

Це додаткове підтвердження [Issue #19](https://github.com/honest-honeypot/staynow/issues/19).

Отже, сім невдалих тестових виконань не означають сім різних дефектів.

### 9.3. Зміни в реєстрі дефектів після рев'ю чернетки (03.12.2026)

- Issues #20–#23 **видалено з трекера**: вони дублювали BUG-03 … BUG-05 і не мали власних падаючих тестів.
  Актуальний реєстр дефектів модуля — #16, #17, #18, #19, #24.
- Звіт BUG-01 ([#15](https://github.com/honest-honeypot/staynow/issues/15)) **відкликано як не дефект**: метод `isWeekendNight` відповідає BL-30 SRS-1.1
  (вихідні — ночі з суботи на неділю та з неділі на понеділок), а очікуване значення старого тесту було взято
  з Javadoc модуля. Тест переписано (`weekendNightsAreSaturdayAndSundayNights`) і він проходить.
- Натомість зареєстровано BUG-06 ([#24](https://github.com/honest-honeypot/staynow/issues/24), BL-50): `nightPrice` округлює `RoundingMode.DOWN` замість
  `HALF_UP`. Приклад: 100.03 × 1.30 = 130.0390 → модуль повертає 130.03, за SRS очікується 130.04.

## 10. Налаштування GitHub Codespaces

Під час первинного запуску Selenium виникла помилка:

```text
SessionNotCreatedException:
session not created: Chrome instance exited
```

Під час ручного запуску Chrome виявлено відсутню бібліотеку:

```text
libatk-1.0.so.0:
cannot open shared object file
```

Після встановлення системних бібліотек браузер почав працювати.

Приклад команди для Ubuntu з пакетами `t64`:

```bash
sudo apt-get update

sudo apt-get install -y \
  libatk1.0-0t64 \
  libatk-bridge2.0-0t64 \
  libnss3 \
  libnspr4 \
  libdbus-1-3 \
  libx11-xcb1 \
  libxcomposite1 \
  libxdamage1 \
  libxfixes3 \
  libxrandr2 \
  libgbm1 \
  libasound2t64 \
  libatspi2.0-0t64 \
  libgtk-3-0t64 \
  libcups2t64 \
  libdrm2
```

У `WebDriverFactory.java` для Chrome використовуються:

```text
--headless=new
--window-size=1280,900
--no-sandbox
--disable-dev-shm-usage
```

Під час запуску з Chrome 158 та Selenium 4.21.0 виводилися попередження щодо Chrome DevTools Protocol.

Попередження не перешкодили успішному проходженню 11 UI-тестів.

## 11. Артефакти спринту

| Артефакт | Посилання |
|---|---|
| План тестування | [test-plan.md](test-plan.md) |
| Протокол відтворення аудитора-опонента | [review.md](review.md) |
| Протокол code review тест-класів | [code-review.md](code-review.md) |
| Ретроспектива | [retro.md](retro.md) |
| Матриця покриття | [coverage-matrix.md](../../qa-staynow/docs/coverage-matrix.md) |
| Підсумок Maven Surefire | [surefire-summary.md](../../qa-staynow/docs/surefire-summary.md) |
| UI-сценарії | [ui-scenarios.md](../../qa-staynow/docs/ui-scenarios.md) |
| Selenium IDE | [staynow.side](../../qa-staynow/selenium-ide/staynow.side) |
| Код модульних тестів | [JUnit-каталог](../../qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/) |
| Selenium WebDriver-тести | [UI-каталог](../../qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/ui/) |
| GitHub Issues | [Список дефектів](https://github.com/honest-honeypot/staynow/issues) |

## 12. Висновки

У Спринті 4 команда реалізувала автоматизоване тестування бізнес-логіки StayNow та вебінтерфейсу демонстраційного застосунку.

За результатами JUnit-тестування Run 1 виконано 47 тестових випадків: 40 пройшли, 7 завершилися
падіннями. Після правок за рев'ю набір складає 66 виконань, очікувано з тими самими 7 падіннями.

Сім падінь відповідають п'яти різним дефектам, зареєстрованим у GitHub Issues #16, #17, #18, #19 і #24.

За результатами Selenium WebDriver-тестування успішно пройшли всі 11 UI-тестів.

Перенесення `BoundaryValuesTest.java` до каталогу тестів Maven дозволило включити дев'ять додаткових виконань у звіт Surefire.

Для відтворюваності результатів задокументовано команди запуску, особливості GitHub Codespaces і залежності Chrome.

Наступні завдання: виправлення дефектів бізнес-логіки, повторне тестування та завершення аудиту тестової документації.
