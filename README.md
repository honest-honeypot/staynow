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

**Трекер дефектів:** [GitHub Issues, мітка `sprint:3`](https://github.com/honest-honeypot/staynow/issues?q=is%3Aissue+label%3A%22sprint%3A3%22).

**Підсумок прогону Run 1:** 46 тест-кейсів — 30 passed, 11 failed, 5 blocked; 11 звітів про дефекти п'яти рівнів severity.

## Артефакти спринта 4

**Тема:** автоматизоване тестування бізнес-логіки StayNow за допомогою JUnit 5 та вебінтерфейсу за допомогою Selenium.

**Керівник тестування:** Журавський Владислав.

| Артефакт | Файл | Відповідальний |
|---|---|---|
| Підсумок спринта | [docs/sprint4/README.md](docs/sprint4/README.md) | Керівник тестування |
| План тестування | [docs/sprint4/test-plan.md](docs/sprint4/test-plan.md) | Керівник тестування, команда |
| Протокол рецензування | [docs/sprint4/review.md](docs/sprint4/review.md) | Скрам-майстер / рецензент |
| Ретроспектива | [docs/sprint4/retro.md](docs/sprint4/retro.md) | Скрам-майстер |
| Java-модуль із тестами | [qa-staynow/](qa-staynow/) | Уся команда |
| Матриця покриття BL | [qa-staynow/docs/coverage-matrix.md](qa-staynow/docs/coverage-matrix.md) | Тест-аналітик |
| Підсумок Maven Surefire | [qa-staynow/docs/surefire-summary.md](qa-staynow/docs/surefire-summary.md) | Керівник тестування |
| UI-сценарії | [qa-staynow/docs/ui-scenarios.md](qa-staynow/docs/ui-scenarios.md) | Інженер з тестування |
| Проєкт Selenium IDE | [qa-staynow/selenium-ide/staynow.side](qa-staynow/selenium-ide/staynow.side) | Інженер з тестування |

### Бізнес-логіка

У Maven-модулі `qa-staynow` реалізовано тестування таких компонентів:

- `BookingValidator.java` — валідація параметрів бронювання.
- `PriceCalculator.java` — розрахунок вартості проживання.
- `Availability.java` — доступність номерів і правила скасування.
- `BookingError.java` — типи помилок бронювання.

Основні класи JUnit-тестів:

- `AvailabilityTest.java`
- `BookingValidatorTest.java`
- `BoundaryValuesTest.java`
- `ExampleTest.java`
- `PriceCalculatorTest.java`

Усі ці класи знаходяться в каталозі:

`qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/`

`BoundaryValuesTest.java` перенесено до каталогу тестів Maven-модуля. У `docs/sprint4/` цього файлу немає.

### Вебінтерфейс

Для UI-тестування використовуються:

- `AdminAuthUiTest.java` — 4 тестові виконання.
- `HomeAndContactUiTest.java` — 7 тестових виконань.
- `WebDriverFactory.java` — створення ChromeDriver або FirefoxDriver.

Шлях до Selenium WebDriver-тестів:

`qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/ui/`

Крім того, в репозиторії зберігається проєкт Selenium IDE:

`qa-staynow/selenium-ide/staynow.side`

### Підсумкові результати

**Дата останніх перевірених запусків:** 01.12.2026.

| Набір тестів | Усього | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| JUnit 5 — бізнес-логіка | 47 | 40 | 7 | 0 | 0 |
| Selenium WebDriver — UI | 11 | 11 | 0 | 0 | 0 |
| **Разом** | **58** | **51** | **7** | **0** | **0** |

Це сума двох окремих запусків Maven.

**JUnit:** `BUILD FAILURE`. Сім невдалих тестових виконань підтверджують п'ять різних дефектів бізнес-логіки.

**Selenium WebDriver:** `BUILD SUCCESS`. Усі 11 UI-тестів успішно пройшли.

`BoundaryValuesTest.java` додав дев'ять тестових виконань: сім успішних і два невдалих. Обидва додаткові падіння підтверджують уже відомі дефекти.

### Дефекти Спринту 4

Падіння JUnit-тестів відповідають таким GitHub Issues:

| Issue | Вимога | Проблема |
|---|---|---|
| [#15](https://github.com/honest-honeypot/staynow/issues/15) | BL-30 | Неправильне визначення вихідної ночі |
| [#16](https://github.com/honest-honeypot/staynow/issues/16) | BL-70 | Номер недоступний у день виїзду попереднього гостя |
| [#17](https://github.com/honest-honeypot/staynow/issues/17) | BL-10 | Бронювання рівно на 30 ночей відхиляється |
| [#18](https://github.com/honest-honeypot/staynow/issues/18) | BL-10 | Дата заїзду в минулому не відхиляється |
| [#19](https://github.com/honest-honeypot/staynow/issues/19) | BL-60 | За скасування рівно за 7 днів нараховується штраф |

Додатково в GitHub зареєстровано:

- [#20](https://github.com/honest-honeypot/staynow/issues/20) — прийняття минулої дати заїзду.
- [#21](https://github.com/honest-honeypot/staynow/issues/21) — помилка націнки для шести ночей.
- [#22](https://github.com/honest-honeypot/staynow/issues/22) — помилка розрахунку зі знижкою 10% для семи ночей.
- [#23](https://github.com/honest-honeypot/staynow/issues/23) — помилка штрафу при скасуванні рівно за 24 години.

Ці додаткові Issues не враховані як окремі падіння в наведеному запуску JUnit.

Повний перелік: [GitHub Issues Спринту 4](https://github.com/honest-honeypot/staynow/issues?q=is%3Aissue+label%3A%22sprint%3A4%22).

## Запуск автоматизованих тестів

### Передумови

- Java Development Kit із підтримкою компіляції під Java 17.
- Apache Maven.
- Chrome або Chromium для WebDriver-тестування.
- Системні бібліотеки браузера в контейнерному Linux-середовищі.

Maven-модуль має `maven.compiler.release=17`.

### Перехід до Maven-модуля

Із кореня репозиторію:

```bash
cd qa-staynow
```

### Запуск JUnit

```bash
mvn clean test
```

UI-тести з тегом `ui` виключені за замовчуванням налаштуваннями `pom.xml`.

Останній перевірений результат:

```text
Tests run: 47, Failures: 7, Errors: 0, Skipped: 0
BUILD FAILURE
```

Це очікуваний результат для поточної версії бізнес-логіки з невиправленими дефектами.

### Запуск Selenium WebDriver

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

Останній перевірений результат:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Запуск окремого UI-тесту:

```bash
mvn test -Dtest=AdminAuthUiTest#validAdminLoginOpensAdminPanel -DexcludedGroups=none
```

### Налаштування Chrome в Codespaces

У перевіреному середовищі Selenium Manager використовував Chrome і ChromeDriver версії `158.0.8127.88`.

Для контейнерного середовища в `WebDriverFactory.java` налаштовано аргументи:

```text
--headless=new
--window-size=1280,900
--no-sandbox
--disable-dev-shm-usage
```

Для Ubuntu з пакетами `t64` бібліотеки браузера можна встановити так:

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

Наявність і назви пакетів залежать від дистрибутива Linux.

Під час перевірки з Chrome 158 та Selenium 4.21.0 виникали попередження про відсутність відповідної реалізації Chrome DevTools Protocol (CDP). Вони не перешкодили проходженню UI-тестів.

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
├── docs/
│   ├── team/
│   │   └── charter.md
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
│   ├── sprint2/
│   │   ├── README.md
│   │   ├── requirements-defects.xlsx
│   │   ├── SRS-1.1.md
│   │   ├── test-plan.md
│   │   ├── task-board.md
│   │   └── retro-sprint2.md
│   ├── sprint3/
│   │   ├── README.md
│   │   ├── test-cases.xlsx
│   │   ├── execution-log.xlsx
│   │   ├── bug-reports.md
│   │   ├── audit.md
│   │   ├── task-board.md
│   │   ├── retro.md
│   │   └── attachments/
│   └── sprint4/
│       ├── README.md
│       ├── test-plan.md
│       ├── review.md
│       └── retro.md
└── qa-staynow/
    ├── README.md
    ├── pom.xml
    ├── .gitignore
    ├── docs/
    │   ├── coverage-matrix.md
    │   ├── surefire-summary.md
    │   └── ui-scenarios.md
    ├── selenium-ide/
    │   ├── staynow.side
    │   └── export/
    └── src/
        ├── main/java/ua/kpi/tzyapz/staynow/
        │   ├── Availability.java
        │   ├── BookingError.java
        │   ├── BookingValidator.java
        │   └── PriceCalculator.java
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

`docs/sprint4/README.md` — підсумкова документація Спринту 4.

`qa-staynow/README.md` — документація Java-модуля.

`qa-staynow/docs/coverage-matrix.md` — матриця покриття бізнес-вимог.

`qa-staynow/docs/surefire-summary.md` — зведені результати тестування.

`qa-staynow/docs/ui-scenarios.md` — документація UI-сценаріїв.

## Підсумок

У Спринтах 1–4 команда послідовно виконала аналіз продукту, моделювання бізнес-процесів, перевірку вимог, ручне тестування та автоматизацію перевірок бізнес-логіки й вебінтерфейсу.

У Спринті 4 реалізовано 47 виконань JUnit-тестів і 11 виконань Selenium WebDriver-тестів.

Сім падінь JUnit підтверджують п'ять різних дефектів бізнес-логіки. Усі 11 UI-тестів пройшли успішно.

Наступні кроки — виправлення зареєстрованих дефектів, повторне тестування та перевірка відтворюваності результатів у чистому середовищі.

У четвертому спринті автоматизовані перевірки виявили п'ять падінь JUnit-тестів, пов'язаних із дефектами бізнес-логіки. Водночас усі 11 Selenium WebDriver-тестів успішно пройшли.

Наступні кроки — виправлення підтверджених дефектів, повторне тестування та перевірка відтворюваності результатів у чистому середовищі.
