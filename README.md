# Honest Honeypot — П4 «СтейНау»

Репозиторій команди з дисципліни «Технології забезпечення якості програмних засобів»,
командний формат лабораторних робіт.

**Продукт:** П4 «СтейНау» — система онлайн-бронювання для малих готелів і гостьових будинків.
**Demo-застосунок поточної версії:** [automationintesting.online](https://automationintesting.online)
**Поточний спринт:** 3 — «Тест-кейси і дефекти».

## Склад команди

| ПІБ | GitHub | Роль у спринті 1 |
|---|---|---|
| Оніщук Максим | [Makhimn](https://github.com/Makhimn) | Керівник тестування |
| Оліневич Богдан | [alkawforever88](https://github.com/alkawforever88) | Тест-аналітик |
| Вориняк Василь | [honest-honeypot](https://github.com/honest-honeypot) | Інженер з тестування |
| Валюх Артем | [ArtemValiukh](https://github.com/ArtemValiukh) | Скрам-майстер / рецензент |
| Журавський Владислав | [vladzh20](https://github.com/vladzh20) | Аудитор-опонент |

Ролі змінюються щоспринта за графіком ротації у [статуті команди](docs/team/charter.md).

## Артефакти спринта 1

| Артефакт | Файл | Відповідальний |
|---|---|---|
| Характеристика продукту, ролі, процеси, таблиці елементів BPMN | [docs/sprint1/product.md](docs/sprint1/product.md) | Керівник тестування, Тест-аналітик |
| Беклог user stories і трасування «Очікування → Stories» | [docs/sprint1/backlog.md](docs/sprint1/backlog.md) | Тест-аналітик |
| BPMN-моделі бізнес-процесів | [docs/sprint1/bpmn/](docs/sprint1/bpmn/) | Інженер з тестування |
| Протокол рецензування моделей | [docs/sprint1/bpmn/review.md](docs/sprint1/bpmn/review.md) | Скрам-майстер / рецензент |
| Таблиця розподілу задач | [docs/sprint1/tasks.md](docs/sprint1/tasks.md) | Скрам-майстер |
| Акт аудиту | [docs/sprint1/audit.md](docs/sprint1/audit.md) | Аудитор-опонент |
| Протокол ретроспективи | [docs/sprint1/retro.md](docs/sprint1/retro.md) | Скрам-майстер |
| Статут команди | [docs/team/charter.md](docs/team/charter.md) | Уся команда |

## Артефакти спринта 2

| Артефакт | Файл | Відповідальний |
|---|---|---|
| Реєстр дефектів вимог | [docs/sprint2/requirements-defects.xlsx](docs/sprint2/requirements-defects.xlsx) | Тест-аналітик |
| Виправлена специфікація SRS 1.1 з журналом змін | [docs/sprint2/SRS-1.1.md](docs/sprint2/SRS-1.1.md) | Тест-аналітик |
| План тестування: рівні, типи, інструменти | [docs/sprint2/test-plan.md](docs/sprint2/test-plan.md) | Інженер з тестування |
| Таблиця задач і розподіл розділів SRS | [docs/sprint2/task-board.md](docs/sprint2/task-board.md) | Скрам-майстер, Керівник тестування |
| Протокол ретроспективи | [docs/sprint2/retro-sprint2.md](docs/sprint2/retro-sprint2.md) | Скрам-майстер |
| Підсумок спринта | [docs/sprint2/README.md](docs/sprint2/README.md) | Команда |

## Артефакти спринта 3

| Артефакт | Файл | Відповідальний |
|---|---|---|
| Тест-кейси, покриття вимог, протокол рецензування | [docs/sprint3/test-cases.xlsx](docs/sprint3/test-cases.xlsx) | Тест-аналітик |
| Журнал виконання і середовище | [docs/sprint3/execution-log.xlsx](docs/sprint3/execution-log.xlsx) | Інженер з тестування |
| Звіти про дефекти і вкладення | [docs/sprint3/bug-reports.md](docs/sprint3/bug-reports.md) | Інженер з тестування |
| Акт аудитора-опонента | [docs/sprint3/audit.md](docs/sprint3/audit.md) | Аудитор-опонент |
| Таблиця розподілу задач | [docs/sprint3/task-board.md](docs/sprint3/task-board.md) | Скрам-майстер |
| Протокол ретроспективи | [docs/sprint3/retro.md](docs/sprint3/retro.md) | Скрам-майстер |
| Зведення спринта: статистика і покриття | [docs/sprint3/README.md](docs/sprint3/README.md) | Керівник тестування |

**Трекер дефектів:** [GitHub Issues цього репозиторію, мітка `sprint:3`](https://github.com/honest-honeypot/staynow/issues?q=is%3Aissue+label%3A%22sprint%3A3%22).

**Підсумок прогону Run 1:** 46 тест-кейсів — 30 passed, 11 failed, 5 blocked; 11 звітів про дефекти п'яти рівнів severity.

## Артефакти спринта 4

**Тема:** автоматизація тестування бізнес-логіки StayNow за допомогою JUnit 5 та вебінтерфейсу за допомогою Selenium.

**Керівник тестування:** Журавський Владислав.

| Артефакт | Файл | Відповідальний |
|---|---|---|
| Підсумок спринта 4 | [docs/sprint4/README.md](docs/sprint4/README.md) | Керівник тестування |
| План тестування | [docs/sprint4/test-plan.md](docs/sprint4/test-plan.md) | Керівник тестування, команда |
| Протокол рецензування | [docs/sprint4/review.md](docs/sprint4/review.md) | Скрам-майстер / рецензент |
| Ретроспектива | [docs/sprint4/retro.md](docs/sprint4/retro.md) | Скрам-майстер |
| Java-модуль з автотестами | [qa-staynow/](qa-staynow/) | Уся команда |
| Матриця покриття бізнес-вимог | [qa-staynow/docs/coverage-matrix.md](qa-staynow/docs/coverage-matrix.md) | Тест-аналітик |
| Звіт Maven Surefire | [qa-staynow/docs/surefire-summary.md](qa-staynow/docs/surefire-summary.md) | Керівник тестування |
| UI-сценарії | [qa-staynow/docs/ui-scenarios.md](qa-staynow/docs/ui-scenarios.md) | Інженер з тестування |
| Selenium IDE | [qa-staynow/selenium-ide/staynow.side](qa-staynow/selenium-ide/staynow.side) | Інженер з тестування |
| Аудит тестів і середовища | GitHub Issues, перевірка відтворюваності | Аудитор-опонент |

### Автоматизоване тестування бізнес-логіки

Для модульного тестування створено Maven-модуль `qa-staynow`, який містить:

- `BookingValidator.java` — перевірка параметрів бронювання.
- `PriceCalculator.java` — розрахунок вартості проживання.
- `Availability.java` — перевірка доступності номерів і правил скасування.
- `BookingError.java` — типи помилок бронювання.

JUnit 5 тести розташовані в:

`qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/`

Основні тестові класи:

- `BookingValidatorTest.java`
- `PriceCalculatorTest.java`
- `AvailabilityTest.java`
- `BoundaryValuesTest.java`
- `ExampleTest.java`

`BoundaryValuesTest.java` розташований у каталозі тестів Maven-модуля разом з іншими JUnit-тестами, а не в `docs/sprint4/`.

### Автоматизоване UI-тестування

Для тестування вебінтерфейсу використано Selenium WebDriver і Selenium IDE.

Тестові класи WebDriver:

- `AdminAuthUiTest.java`
- `HomeAndContactUiTest.java`

Допоміжна фабрика браузерів:

- `WebDriverFactory.java`

UI-тести розташовані в:

`qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/ui/`

Файл проєкту Selenium IDE:

`qa-staynow/selenium-ide/staynow.side`

### Результати виконання тестів

Станом на **01.12.2026** отримано такі результати:

| Тип тестування | Усього | Passed | Failed | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| JUnit 5 — бізнес-логіка | 38 | 33 | 5 | 0 | 0 |
| Selenium WebDriver — UI | 11 | 11 | 0 | 0 | 0 |
| **Разом** | **49** | **44** | **5** | **0** | **0** |

Результати отримано під час двох окремих запусків Maven.

**JUnit:** `BUILD FAILURE` через п'ять тестів, які виявили невідповідності бізнес-логіки.

**Selenium WebDriver:** `BUILD SUCCESS`, усі 11 UI-тестів пройшли.

### Виявлені дефекти

П'ять падінь JUnit-тестів пов'язані з такими GitHub Issues:

| Issue | Вимога | Опис дефекту |
|---|---|---|
| [#15](https://github.com/honest-honeypot/staynow/issues/15) | BL-30 | Неправильне визначення вихідної ночі в `PriceCalculator` |
| [#16](https://github.com/honest-honeypot/staynow/issues/16) | BL-70 | Некоректна доступність номера в день виїзду попереднього гостя |
| [#17](https://github.com/honest-honeypot/staynow/issues/17) | BL-10 | Відхилення бронювання рівно на 30 ночей |
| [#18](https://github.com/honest-honeypot/staynow/issues/18) | BL-10 | Прийняття дати заїзду в минулому |
| [#19](https://github.com/honest-honeypot/staynow/issues/19) | BL-60 | Нарахування штрафу при скасуванні рівно за 7 днів |

Також у GitHub зареєстровані додаткові дефекти:

- [#20](https://github.com/honest-honeypot/staynow/issues/20) — бронювання на минулі дати.
- [#21](https://github.com/honest-honeypot/staynow/issues/21) — некоректна націнка при розрахунку шести ночей.
- [#22](https://github.com/honest-honeypot/staynow/issues/22) — некоректна вартість зі знижкою 10% для семи ночей.
- [#23](https://github.com/honest-honeypot/staynow/issues/23) — нарахування штрафу за скасування рівно за 24 години.

Додаткові Issues не включено як окремі падіння до статистики поточного запуску JUnit.

**Трекер дефектів Спринту 4:** [GitHub Issues](https://github.com/honest-honeypot/staynow/issues?q=is%3Aissue+label%3A%22sprint%3A4%22).

Докладні результати наведені в [README Спринту 4](docs/sprint4/README.md) та [Surefire Summary](qa-staynow/docs/surefire-summary.md).

## Запуск автоматизованих тестів

### Передумови

- JDK із підтримкою Java 17.
- Apache Maven.
- Google Chrome або Chromium для Selenium WebDriver.
- Системні бібліотеки браузера, якщо тести запускаються в Linux-контейнері.

Для відтворення перевіреного середовища використовувався GitHub Codespaces.

Перейти до Maven-модуля:

```bash
cd qa-staynow
```

### Запуск JUnit-тестів

```bash
mvn clean test
```

У `pom.xml` UI-тести з тегом `ui` виключені за замовчуванням.

Через зафіксовані дефекти бізнес-логіки останній запуск JUnit завершився `BUILD FAILURE`.

### Запуск Selenium WebDriver

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

Результат останнього запуску:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Для запуску одного UI-тесту:

```bash
mvn test -Dtest=AdminAuthUiTest#validAdminLoginOpensAdminPanel -DexcludedGroups=none
```

### Налаштування Chrome в GitHub Codespaces

Під час роботи з Selenium Manager у Codespaces було використано Chrome і ChromeDriver версії `158.0.8127.88`.

Для контейнерного середовища в `WebDriverFactory.java` налаштовано аргументи Chrome:

```text
--headless=new
--window-size=1280,900
--no-sandbox
--disable-dev-shm-usage
```

У перевіреному середовищі Ubuntu для запуску браузера також знадобилися системні бібліотеки.

Приклад встановлення для Ubuntu з пакетами `t64`:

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

Назви пакетів можуть відрізнятися залежно від версії Ubuntu.

Під час тестів виникали попередження про відсутність CDP-реалізації для Chrome 158 у Selenium 4.21.0. Ці попередження не завадили успішному виконанню 11 UI-тестів.

## BPMN-моделі

| № | Процес | Джерело | Експорт |
|---|---|---|---|
| 01 | Бронювання номера | [01_booking.drawio](docs/sprint1/bpmn/01_booking.drawio) | [01_booking.pdf](docs/sprint1/bpmn/01_booking.pdf) |
| 02 | Заселення і виселення | [02_checkin_checkout.drawio](docs/sprint1/bpmn/02_checkin_checkout.drawio) | [02_checkin_checkout.pdf](docs/sprint1/bpmn/02_checkin_checkout.pdf) |
| 03 | Скасування і повернення коштів | [03_cancellation_refund.drawio](docs/sprint1/bpmn/03_cancellation_refund.drawio) | [03_cancellation_refund.pdf](docs/sprint1/bpmn/03_cancellation_refund.pdf) |
| 04 | Обробка повідомлень гостей | [04_guest_messages.drawio](docs/sprint1/bpmn/04_guest_messages.drawio) | [04_guest_messages.pdf](docs/sprint1/bpmn/04_guest_messages.pdf) |

Моделі побудовано в **diagrams.net** з бібліотекою фігур BPMN 2.0 за текстовими таблицями елементів із `product.md`.

Щоб відкрити джерело: [app.diagrams.net](https://app.diagrams.net) → *File → Open From → Device*.

Деталі — у [docs/sprint1/bpmn/README.md](docs/sprint1/bpmn/README.md).

## Структура репозиторію

```text
staynow/
├── README.md
├── .gitignore
│
├── docs/
│   ├── team/
│   │   └── charter.md
│   │
│   ├── sprint1/
│   │   ├── product.md
│   │   ├── backlog.md
│   │   ├── tasks.md
│   │   ├── audit.md
│   │   ├── retro.md
│   │   └── bpmn/
│   │       ├── README.md
│   │       ├── review.md
│   │       └── NN_*.drawio / NN_*.pdf
│   │
│   ├── sprint2/
│   │   ├── README.md
│   │   ├── requirements-defects.xlsx
│   │   ├── SRS-1.1.md
│   │   ├── test-plan.md
│   │   ├── task-board.md
│   │   └── retro-sprint2.md
│   │
│   ├── sprint3/
│   │   ├── README.md
│   │   ├── test-cases.xlsx
│   │   ├── execution-log.xlsx
│   │   ├── bug-reports.md
│   │   ├── audit.md
│   │   ├── task-board.md
│   │   ├── retro.md
│   │   └── attachments/
│   │
│   └── sprint4/
│       ├── README.md
│       ├── test-plan.md
│       ├── review.md
│       └── retro.md
│
└── qa-staynow/
    ├── pom.xml
    ├── README.md
    ├── .gitignore
    │
    ├── docs/
    │   ├── coverage-matrix.md
    │   ├── surefire-summary.md
    │   └── ui-scenarios.md
    │
    ├── selenium-ide/
    │   ├── staynow.side
    │   └── export/
    │
    └── src/
        ├── main/java/ua/kpi/tzyapz/staynow/
        │   ├── Availability.java
        │   ├── BookingError.java
        │   ├── BookingValidator.java
        │   └── PriceCalculator.java
        │
        └── test/java/ua/kpi/tzyapz/staynow/
            ├── AvailabilityTest.java
            ├── BookingValidatorTest.java
            ├── BoundaryValuesTest.java
            ├── ExampleTest.java
            ├── PriceCalculatorTest.java
            └── ui/
                ├── AdminAuthUiTest.java
                ├── HomeAndContactUiTest.java
                └── WebDriverFactory.java
```

`docs/sprint4/README.md` — підсумкова документація четвертого спринту.

`qa-staynow/README.md` — інструкція для роботи безпосередньо з Maven-модулем.

`qa-staynow/docs/coverage-matrix.md` — матриця покриття бізнес-вимог.

`qa-staynow/docs/surefire-summary.md` — результати виконання автоматизованих тестів.

`qa-staynow/docs/ui-scenarios.md` — опис сценаріїв Selenium.

`qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/BoundaryValuesTest.java` — JUnit-тести граничних значень.

Артефакти наступних спринтів додаються в окремих каталогах `docs/sprint5/` тощо.

## Підсумок

Протягом Спринтів 1–4 команда виконала аналіз продукту, опис бізнес-процесів, перевірку вимог, ручне тестування та автоматизацію перевірок бізнес-логіки й вебінтерфейсу.

У четвертому спринті автоматизовані перевірки виявили п'ять падінь JUnit-тестів, пов'язаних із дефектами бізнес-логіки. Водночас усі 11 Selenium WebDriver-тестів успішно пройшли.

Наступні кроки — виправлення підтверджених дефектів, повторне тестування та перевірка відтворюваності результатів у чистому середовищі.
