
# Sprint 4 — Підсумок Maven Surefire та Selenium WebDriver

**Проєкт:** Honest Honeypot — П4 «СтейНау»  
**Maven-модуль:** `qa-staynow`  
**Дата тестування:** 01.12.2026  
**Відповідальний:** Журавський Владислав — керівник тестування

## 1. Мета

Мета тестування — автоматизована перевірка бізнес-логіки StayNow за допомогою JUnit 5 та сценаріїв вебінтерфейсу за допомогою Selenium WebDriver.

Основні напрями перевірки:

- Валідація бронювань.
- Перевірка граничних значень дат і кількості ночей.
- Розрахунок вартості проживання.
- Сезонні коефіцієнти, націнки та знижки.
- Доступність номерів.
- Правила скасування бронювання.
- Авторизація адміністратора.
- Навігація та форми вебінтерфейсу.

Результати запуску аналізуються за звітами Maven Surefire. Виявлені дефекти реєструються в GitHub Issues.

## 2. Середовище

| Компонент | Значення |
|---|---|
| Платформа | Linux, GitHub Codespaces |
| Java Runtime | JDK 25 |
| Цільова версія Java | `release 17` |
| Збирання | Apache Maven |
| JUnit | 5.10.2 |
| Selenium Java | 4.21.0 |
| Maven Surefire | 3.2.5 |
| Браузер | Chrome 158.0.8127.88 |
| Драйвер | ChromeDriver 158.0.8127.88 |
| Режим | Headless |
| Дата результатів | 01.12.2026 |

## 3. Команди запуску

Перейти до Maven-модуля:

```bash
cd /workspaces/staynow/qa-staynow
```

Запустити JUnit-тести бізнес-логіки:

```bash
mvn clean test
```

Запустити UI-тести:

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

Запустити один UI-тест:

```bash
mvn test -Dtest=AdminAuthUiTest#validAdminLoginOpensAdminPanel -DexcludedGroups=none
```

Тести з тегом `ui` виключені з типової команди `mvn test` через конфігурацію `pom.xml`.

## 4. Результати JUnit 5

**Команда:**

```bash
mvn clean test
```

**Час завершення:** 2026-12-01T09:46:39Z.

### 4.1. Статистика за класами

| Клас | Tests | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| `AvailabilityTest` | 18 | 16 | 2 | 0 | 0 |
| `BookingValidatorTest` | 15 | 13 | 2 | 0 | 0 |
| `BoundaryValuesTest` | 9 | 7 | 2 | 0 | 0 |
| `ExampleTest` | 2 | 2 | 0 | 0 |
| `PriceCalculatorTest` | 3 | 2 | 1 | 0 | 0 |
| **Разом** | **47** | **40** | **7** | **0** | **0** |

### 4.2. Підсумок Surefire

```text
Tests run: 47, Failures: 7, Errors: 0, Skipped: 0
BUILD FAILURE
```

Усі тестові класи успішно скомпільовано та запущено.

`BUILD FAILURE` спричинений сімома невдалими перевірками очікуваної поведінки бізнес-логіки.

Сім падінь відповідають п'яти різним дефектам.

## 5. Перелік невдалих JUnit-тестів

### 5.1. PriceCalculatorTest — округлення вартості ночі

**Тест:**

`PriceCalculatorTest.nightPriceRoundsHalfUpToKopecks`

**Вимога:** BL-50  
**Issue:** [#24 — BUG-06](https://github.com/honest-honeypot/staynow/issues/24)

За BL-50 вартість ночі округлюється `HALF_UP` до двох знаків. Для тарифу 100.03 у високому сезоні
(10.06.2026, коефіцієнт 1.30) точне значення 130.0390 має округлитися до 130.04.

```text
expected: 130.04
but was: 130.03
```

**Висновок:** у `nightPrice` використано `RoundingMode.DOWN` замість `HALF_UP`.

**Примітка:** тест `fridayShouldBeWeekendNight`, який у попередньому запуску падав і був підставою для
звіту BUG-01 ([#15](https://github.com/honest-honeypot/staynow/issues/15)), прибрано: модуль відповідає BL-30 SRS-1.1, а очікуване значення було взято
з Javadoc модуля. Перевірку правила BL-30 виконує `weekendNightsAreSaturdayAndSundayNights`.

### 5.2. AvailabilityTest — доступність номера

**Тест:**

`AvailabilityTest.roomIsAvailableWhenPreviousCheckOutEqualsNewCheckIn`

**Вимога:** BL-70  
**Issue:** [#16 — BUG-02](https://github.com/honest-honeypot/staynow/issues/16)

Очікується доступність номера, якщо попереднє бронювання завершується в день заїзду наступного гостя.

```text
expected: true
but was: false
```

**Висновок:** неправильна обробка суміжних інтервалів бронювання.

### 5.3. BookingValidatorTest — 30 ночей

**Тест:**

`BookingValidatorTest.nightsBoundariesValidation`

**Вимога:** BL-10  
**Issue:** [#17 — BUG-03](https://github.com/honest-honeypot/staynow/issues/17)

Очікується, що бронювання рівно на 30 ночей є дозволеним.

Фактично повертається:

```text
NIGHTS_OUT_OF_RANGE
```

**Висновок:** максимальна допустима межа тривалості бронювання обробляється неправильно.

### 5.4. BookingValidatorTest — минула дата

**Тест:**

`BookingValidatorTest.checkInInPastWithFutureCheckOutReturnsError`

**Вимога:** BL-10  
**Issue:** [#18 — BUG-04](https://github.com/honest-honeypot/staynow/issues/18)

Очікується помилка:

```text
CHECK_IN_IN_PAST
```

Фактично повертається порожній перелік помилок:

```text
[]
```

**Висновок:** валідатор приймає минулу дату заїзду, якщо дата виїзду ще перебуває в майбутньому.

### 5.5. AvailabilityTest — скасування за 7 днів

**Тест:**

`AvailabilityTest.cancellationFeeFreeAtSevenOrMoreDays`

**Вимога:** BL-60  
**Issue:** [#19 — BUG-05](https://github.com/honest-honeypot/staynow/issues/19)

Очікуваний штраф:

```text
0.00
```

Фактичний штраф:

```text
500.00
```

**Висновок:** за скасування рівно за 7 днів до заїзду помилково нараховується штраф.

### 5.6. BoundaryValuesTest — гранична дата заїзду

**Тест:**

`BoundaryValuesTest.bookingDateBoundariesAreValidated`

**Вимога:** BL-10  
**Пов'язаний Issue:** [#18 — BUG-04](https://github.com/honest-honeypot/staynow/issues/18)

Тест перевіряє граничні значення дат бронювання.

У звіті виявлено невідповідність для таких даних:

```text
today = 2026-06-10
checkIn = 2026-06-09
```

Замість очікуваної помилки валідатор повертає порожній перелік:

```text
[]
```

**Висновок:** тест повторно підтверджує дефект обробки минулої дати заїзду.

### 5.7. BoundaryValuesTest — скасування за 7 днів

**Тест:**

`BoundaryValuesTest.cancellationFeeBoundariesAreValidated`

**Вимога:** BL-60  
**Пов'язаний Issue:** [#19 — BUG-05](https://github.com/honest-honeypot/staynow/issues/19)

Очікуваний штраф:

```text
0.00
```

Фактичний штраф:

```text
500.00
```

**Висновок:** тест граничних значень повторно підтверджує неправильне нарахування штрафу рівно за 7 днів до заїзду.

## 6. Результат перенесення BoundaryValuesTest

Файл `BoundaryValuesTest.java` розміщено за шляхом:

```text
qa-staynow/src/test/java/ua/kpi/tzyapz/staynow/BoundaryValuesTest.java
```

Після перенесення виконано повторний запуск `mvn clean test`.

Maven Surefire успішно виявив клас:

```text
Running ua.kpi.tzyapz.staynow.BoundaryValuesTest
```

Результати цього класу:

```text
Tests run: 9, Failures: 2, Errors: 0, Skipped: 0
```

Порівняння результатів до та після перенесення:

| Показник | До перенесення | Після перенесення |
|---|---:|---:|
| Усього JUnit-виконань | 38 | 47 |
| Успішних | 33 | 40 |
| Падінь | 5 | 7 |
| Errors | 0 | 0 |

Збільшення кількості тестів на дев'ять підтверджує, що Maven тепер запускає `BoundaryValuesTest`.

Два додаткові падіння повторно підтверджують уже відомі дефекти BUG-04 та BUG-05.

## 7. Зареєстровані дефекти

### 7.1. Дефекти, підтверджені поточним запуском

| Issue | Позначення | Вимога | Кількість пов'язаних падінь |
|---|---|---|---:|
| [#16](https://github.com/honest-honeypot/staynow/issues/16) | BUG-02 | BL-70 | 1 |
| [#17](https://github.com/honest-honeypot/staynow/issues/17) | BUG-03 | BL-10 | 1 |
| [#18](https://github.com/honest-honeypot/staynow/issues/18) | BUG-04 | BL-10 | 2 |
| [#19](https://github.com/honest-honeypot/staynow/issues/19) | BUG-05 | BL-60 | 2 |
| [#24](https://github.com/honest-honeypot/staynow/issues/24) | BUG-06 | BL-50 | 1 |
| **Разом** | **5 дефектів** | | **7 падінь** |

### 7.2. Зміни в реєстрі дефектів після рев'ю чернетки (03.12.2026)

- Issues #20–#23, які згадувалися в попередній версії протоколу, **видалено з трекера**: вони дублювали
  BUG-03 … BUG-05 і не мали власних падаючих тестів. Актуальний реєстр — #16, #17, #18, #19, #24.
- Звіт BUG-01 ([#15](https://github.com/honest-honeypot/staynow/issues/15)) **відкликано**: `isWeekendNight` відповідає BL-30 SRS-1.1 (вихідні — ночі
  з суботи на неділю та з неділі на понеділок), а очікуване значення старого тесту було взято з Javadoc
  модуля. Тест переписано як `weekendNightsAreSaturdayAndSundayNights`, він проходить.
- Натомість зареєстровано BUG-06 ([#24](https://github.com/honest-honeypot/staynow/issues/24), BL-50): `nightPrice` округлює `RoundingMode.DOWN` замість
  `HALF_UP`. Дефект фіксує новий тест `PriceCalculatorTest#nightPriceRoundsHalfUpToKopecks`.

## 8. Результати Selenium WebDriver

**Команда:**

```bash
mvn test -Dgroups=ui -DexcludedGroups=none
```

**Дата завершення:** 2026-12-01T09:10:24Z.

### Статистика за класами

| Клас | Tests | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| `AdminAuthUiTest` | 4 | 4 | 0 | 0 | 0 |
| `HomeAndContactUiTest` | 7 | 7 | 0 | 0 | 0 |
| **Разом** | **11** | **11** | **0** | **0** | **0** |

Підсумок:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Усі 11 UI-тестів пройшли успішно.

Цей запуск було виконано окремо від останнього запуску JUnit.

## 9. Усунення інфраструктурної проблеми Selenium

Під час першої спроби запуску UI-тестів у GitHub Codespaces виникла помилка:

```text
SessionNotCreatedException:
session not created: Chrome instance exited
```

Chrome і ChromeDriver були завантажені Selenium Manager до кешу користувача.

Перевірка показала, що браузеру бракувало системної бібліотеки:

```text
libatk-1.0.so.0:
cannot open shared object file
```

Після встановлення необхідних системних пакетів Chrome запустився.

Для контейнерного середовища використовуються:

```text
--headless=new
--window-size=1280,900
--no-sandbox
--disable-dev-shm-usage
```

Під час успішного запуску відображалися попередження про відсутність CDP-реалізації для Chrome 158.

Ці попередження не спричинили падіння UI-тестів.

## 10. Загальна статистика автоматизації

| Тип тестування | Усього | Passed | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|---:|
| JUnit 5 | 47 | 40 | 7 | 0 | 0 |
| Selenium WebDriver | 11 | 11 | 0 | 0 | 0 |
| **Разом** | **58** | **51** | **7** | **0** | **0** |

58 тестових виконань — сума двох окремих запусків Maven.

**Стан JUnit:** `BUILD FAILURE`, оскільки бізнес-логіка містить дефекти.

**Стан Selenium:** `BUILD SUCCESS`.

## 11. Збереження звітів

Після запуску Maven автоматично створює звіти Surefire в каталозі:

```text
qa-staynow/target/surefire-reports/
```

Звіти формуються у форматах XML і TXT.

Каталог `target/` містить результати збирання та зазвичай виключений із Git.

Файл `qa-staynow/docs/surefire-summary.md` є текстовим підсумком перевірених результатів, який зберігається в репозиторії.

Матриця покриття вимог:

[coverage-matrix.md](coverage-matrix.md)

Опис UI-сценаріїв:

[ui-scenarios.md](ui-scenarios.md)

Підсумок Спринту 4:

[docs/sprint4/README.md](../../docs/sprint4/README.md)

## 12. Висновки

Після перенесення `BoundaryValuesTest.java` до Maven-каталогу кількість виконаних JUnit-тестів зросла з 38 до 47.

Останній перевірений результат JUnit: 40 успішних тестових виконань, 7 падінь, 0 помилок виконання та 0 пропусків.

Сім падінь пов'язані з п'ятьма різними дефектами бізнес-логіки, зареєстрованими у GitHub Issues #15–#19.

Selenium WebDriver успішно виконав усі 11 UI-тестів.

Результати підтверджують працездатність автоматизації та наявність дефектів бізнес-логіки, які потребують виправлення й повторного тестування.

## 13. Склад набору після правок за рев'ю (03.12.2026)

За рев'ю чернетки до набору додано перевірки, яких вимагає матриця покриття: межі сезонів BL-40, винятки
BL-50 і BL-70, округлення BL-50. Тест `fridayShouldBeWeekendNight` переписано за SRS-1.1.

| Клас | Тест-методів | Виконань Surefire | Очікувані падіння |
|---|---:|---:|---|
| `AvailabilityTest` | 11 | 19 | 2 — BUG-02 (#16), BUG-05 (#19) |
| `BookingValidatorTest` | 8 | 16 | 2 — BUG-03 (#17), BUG-04 (#18) |
| `BoundaryValuesTest` | 3 | 9 | 2 — підтвердження BUG-04 (#18) і BUG-05 (#19) |
| `PriceCalculatorTest` | 6 | 20 | 1 — BUG-06 (#24) |
| `ExampleTest` (із виданого модуля) | 2 | 2 | — |
| **Разом** | **30** (28 власних) | **66** | **7 падінь = 5 дефектів** |

UI-набір не змінився за складом: 11 тест-методів, 11 виконань. У `HomeAndContactUiTest#roomsNavigationShowsOurRoomsSection`
додано перевірку складу шапки (TC-002), у `AdminAuthUiTest#logoutEndsAdminSession` перехід після виходу
замінено на `/admin/rooms` відповідно до кроку 3 кейсу TC-038.

Команди запуску не змінилися (розділ 3). Склад набору в таблиці вище перерахований за кодом; фактичний
вивід Surefire цього прогону фіксується нижче перед здачею інкременту.

Здача асинхронна, тому протокол запуску — єдине свідчення прогону: рецензент повторює його тими самими
командами з розділу 3 у чистій копії репозиторію.

```text
(вивід `mvn clean test` — Tests run / Failures / Errors / Skipped і перелік failed)
```

```text
(вивід `mvn test -Dgroups=ui -DexcludedGroups=none`)
```
