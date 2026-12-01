
# Спринт 4 — Автоматизація тестування StayNow

## 1. Загальна інформація

**Проєкт:** Honest Honeypot — П4 «СтейНау»  
**Продукт:** система онлайн-бронювання для малих готелів і гостьових будинків.  
**Тема спринту:** автоматизація тестування бізнес-логіки та вебінтерфейсу.  
**Дата результатів:** 01.12.2026.

**Мета:** розробити автоматизовані тести бізнес-логіки модуля StayNow за допомогою JUnit 5, реалізувати UI-сценарії за допомогою Selenium та зафіксувати знайдені дефекти в GitHub Issues.

Тестування проводилося на Java-модулі `qa-staynow` і демонстраційному вебзастосунку [automationintesting.online](https://automationintesting.online).

## 2. Команда та ролі

| Учасник | Роль у Спринті 4 |
|---|---|
| Журавський Владислав | Керівник тестування |
| Вориняк Василь | Тест-аналітик |
| Оніщук Максим | Інженер з тестування |
| Оліневич Богдан | Скрам-майстер / рецензент |
| Валюх Артем | Аудитор-опонент |

Керівник тестування координує виконання завдань, перевіряє результати автоматизації та підсумкову документацію.

## 3. Технології та інструменти

| Інструмент | Призначення |
|---|---|
| Java 17 | Цільова версія компіляції модуля |
| Maven | Збирання та запуск тестів |
| JUnit 5 | Модульне тестування бізнес-логіки |
| Selenium WebDriver | Автоматизація вебінтерфейсу |
| Selenium IDE | Запис та експорт UI-сценаріїв |
| Maven Surefire | Виконання тестів і формування звітів |
| GitHub Issues | Реєстрація та супровід дефектів |
| GitHub Codespaces | Середовище запуску тестів |

## 4. Обсяг автоматизованого тестування

### 4.1. Бізнес-логіка

Для модульного тестування використовуються класи:

- `BookingValidatorTest.java` — перевірка правильності параметрів бронювання.
- `PriceCalculatorTest.java` — розрахунок вартості проживання.
- `AvailabilityTest.java` — перевірка доступності номерів і правил скасування.
- `BoundaryValuesTest.java` — перевірки граничних значень.
- `ExampleTest.java` — допоміжні тести.

У тестуванні розглядаються правила BL-10, BL-20, BL-30, BL-40, BL-50, BL-60 і BL-70.

Матриця відповідності вимог і тестів:
[coverage-matrix.md](../../qa-staynow/docs/coverage-matrix.md).

### 4.2. Вебінтерфейс

Реалізовані UI-тести:

| Клас | Кількість сценаріїв |
|---|---:|
| `AdminAuthUiTest` | 4 |
| `HomeAndContactUiTest` | 7 |
| **Разом** | **11** |

Перевіряються авторизація адміністратора, завершення сесії, елементи головної сторінки, навігація, форми та переходи до бронювання.

Детальний опис сценаріїв:
[ui-scenarios.md](../../qa-staynow/docs/ui-scenarios.md).

Проєкт Selenium IDE:
[staynow.side](../../qa-staynow/selenium-ide/staynow.side).

## 5. Запуск автоматизованих тестів

Усі команди виконуються з каталогу `qa-staynow`:

```bash
cd qa-staynow
```

### 5.1. Запуск модульних тестів

```bash
mvn clean test
```

За замовчуванням UI-тести з тегом `ui` виключені налаштуваннями `pom.xml`.

Під час останнього запуску Maven завершив роботу зі статусом `BUILD FAILURE` через п'ять падінь тестів бізнес-логіки.

### 5.2. Запуск Selenium WebDriver

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

Команда запускає тести з тегом `ui` та скасовує встановлене в `pom.xml` виключення цієї групи.

Для запуску одного UI-тесту:

```bash
mvn test -Dtest=AdminAuthUiTest#validAdminLoginOpensAdminPanel -DexcludedGroups=none
```

### 5.3. Особливості GitHub Codespaces

Selenium Manager автоматично отримав Chrome і ChromeDriver версії `158.0.8127.88`.

Для запуску Chrome в контейнерному середовищі використовуються параметри:

```text
--headless=new
--window-size=1280,900
--no-sandbox
--disable-dev-shm-usage
```

У перевіреному середовищі Ubuntu були потрібні додаткові системні бібліотеки браузера.

Приклад команди встановлення:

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

Назви системних пакетів можуть відрізнятися залежно від версії Ubuntu.

Після налаштування середовища усі 11 Selenium WebDriver-тестів успішно пройшли.

Під час запуску виникали попередження щодо відсутності відповідної CDP-реалізації для Chrome 158. Вони не спричинили падіння тестів.

## 6. Результати тестування

Зафіксовано два окремі запуски автоматизованих тестів 01.12.2026.

### 6.1. JUnit 5

Команда:

```bash
mvn clean test
```

| Показник | Значення |
|---|---:|
| Усього виконано | 38 |
| Пройдено | 33 |
| Failures | 5 |
| Errors | 0 |
| Skipped | 0 |

**Результат Maven:** `BUILD FAILURE`.

Причина — п'ять невідповідностей очікуваної та фактичної поведінки бізнес-логіки.

### 6.2. Selenium WebDriver

Команда:

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

| Показник | Значення |
|---|---:|
| Усього виконано | 11 |
| Пройдено | 11 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |

**Результат Maven:** `BUILD SUCCESS`.

### 6.3. Зведена статистика

| Набір тестів | Усього | PASS | FAIL | ERROR |
|---|---:|---:|---:|---:|
| JUnit 5 | 38 | 33 | 5 | 0 |
| Selenium WebDriver | 11 | 11 | 0 | 0 |
| **Разом** | **49** | **44** | **5** | **0** |

Зведена таблиця об'єднує результати двох окремих запусків Maven.

Звіт Surefire:
[surefire-summary.md](../../qa-staynow/docs/surefire-summary.md).

## 7. Зареєстровані дефекти

П'ять падінь JUnit-тестів зіставлено з такими GitHub Issues:

| Issue | Вимога | Опис |
|---|---|---|
| [#15](https://github.com/honest-honeypot/staynow/issues/15) | BL-30 | Неправильно визначається вихідна ніч |
| [#16](https://github.com/honest-honeypot/staynow/issues/16) | BL-70 | Номер недоступний, якщо попередній гість виїжджає в день нового заїзду |
| [#17](https://github.com/honest-honeypot/staynow/issues/17) | BL-10 | Бронювання рівно на 30 ночей відхиляється |
| [#18](https://github.com/honest-honeypot/staynow/issues/18) | BL-10 | Приймається дата заїзду в минулому |
| [#19](https://github.com/honest-honeypot/staynow/issues/19) | BL-60 | При скасуванні рівно за 7 днів утримується штраф |

Також у GitHub Issues зареєстровано додаткові дефекти:

- [#20](https://github.com/honest-honeypot/staynow/issues/20) — бронювання на минулі дати.
- [#21](https://github.com/honest-honeypot/staynow/issues/21) — некоректна націнка для шести ночей.
- [#22](https://github.com/honest-honeypot/staynow/issues/22) — некоректна вартість зі знижкою 10% для семи ночей.
- [#23](https://github.com/honest-honeypot/staynow/issues/23) — штраф за скасування рівно за 24 години.

Ці додаткові Issues не означають чотири додаткові падіння у наведеному запуску JUnit.

## 8. Артефакти Спринту 4

| Артефакт | Посилання |
|---|---|
| План тестування | [test-plan.md](test-plan.md) |
| Протокол рецензування | [review.md](review.md) |
| Ретроспектива | [retro.md](retro.md) |
| Додатковий файл граничних тестів | [BoundaryValuesTest.java](BoundaryValuesTest.java) |
| Матриця покриття | [coverage-matrix.md](../../qa-staynow/docs/coverage-matrix.md) |
| Звіт Maven Surefire | [surefire-summary.md](../../qa-staynow/docs/surefire-summary.md) |
| UI-сценарії | [ui-scenarios.md](../../qa-staynow/docs/ui-scenarios.md) |
| Maven-модуль | [qa-staynow](../../qa-staynow/) |
| GitHub Issues | [список дефектів](https://github.com/honest-honeypot/staynow/issues) |

## 9. Висновки

У Спринті 4 реалізовано автоматизоване тестування бізнес-логіки StayNow та вебінтерфейсу демонстраційного застосунку.

За результатами запусків:

- виконано 38 JUnit-тестів;
- виявлено 5 падінь, пов'язаних із невідповідностями бізнес-логіки;
- успішно виконано 11 Selenium WebDriver-тестів;
- налаштовано запуск браузера Chrome у GitHub Codespaces;
- результати пов'язано з GitHub Issues та документацією тестування.

Наявність зареєстрованих дефектів означає, що бізнес-логіка потребує виправлень і повторного тестування.

Автоматизація UI працює у перевіреному середовищі. Для відтворюваності результатів необхідно зберігати документацію середовища та команд запуску.
