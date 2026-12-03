# Матриця покриття бізнес-логіки

**Автор:** Вориняк Василь
**Джерело вимог:** `docs/sprint2/SRS-1.1.md` (розділ 5)  
**Модуль:** `ua.kpi.tzyapz.staynow` (v1)  
**Оновлено:** 03.12.2026 за рев'ю чернетки — додано межі сезонів, винятки BL-50 і BL-70, правило BL-30 приведено до SRS-1.1

Очікувані значення у всіх тестах взяті з `docs/sprint2/SRS-1.1.md`, розділ 5. Javadoc модуля джерелом вимог не вважається.

Два тести перевіряють контракт модуля, якого немає в SRS-1.1, і позначені в `@DisplayName` як «Контракт
модуля»: `BookingValidatorTest#nullCheckInThrowsNullPointerException` (`null` замість дати) і
`AvailabilityTest#negativeOrNullTotalThrowsIllegalArgumentException` (від'ємна або `null` сума). Вони не
зараховуються до покриття BL-вимог.

| ID вимоги | Клас / метод модуля | Правило та граничні значення | Тест-клас і методи (автор) | Статус на v1 / Дефект | Рецензент |
|---|---|---|---|---|---|
| BL-10 | `BookingValidator.validate` | `checkOut > checkIn` (межі: `checkOut == checkIn`, `checkOut < checkIn`); `nights` у `[1..30]` (межі: `1, 2, 29, 30, 31`); `checkIn >= today` (межі: `today-1`, `today`, `today+1`); `guests` у `[1..capacity]` (межі: `0, 1, capacity, capacity+1`) | `BookingValidatorTest` (Вориняк В.): `validBookingReturnsNoErrors`, `checkOutNotAfterCheckInReturnsError`, `nightsBoundariesValidation`, `checkInInPastWithFutureCheckOutReturnsError`, `guestsBoundariesValidation`; `BoundaryValuesTest` (Валюх А.): `bookingDateBoundariesAreValidated` | Частково Failed: `BUG-03` ([#17](https://github.com/honest-honeypot/staynow/issues/17), відхиляє рівно 30 ночей), `BUG-04` ([#18](https://github.com/honest-honeypot/staynow/issues/18), пропускає `checkIn < today`) | Оліневич Б. (СМ) |
| BL-20 | `BookingValidator.isValidEmail`, `isValidPhone`, `validate(..., email, phone)` | Email формату `local@domain.tld`; телефон `+380` і рівно 9 цифр (межі: 8, 9, 10 цифр, без `+380`, `null`); перевантаження додає `INVALID_EMAIL`, `INVALID_PHONE` | `BookingValidatorTest` (Вориняк В.): `emailAndPhoneFormatsValidation`, `fullValidateAddsContactErrors` | Passed | Оліневич Б. (СМ) |
| BL-30 | `PriceCalculator.isWeekendNight` | Надбавка `+15%` за вихідні ночі: за SRS-1.1 це ночі **з суботи на неділю та з неділі на понеділок** (межі: пт, сб, нд, пн) | `PriceCalculatorTest` (Вориняк В.): `weekendNightsAreSaturdayAndSundayNights` | Passed. Звіт `BUG-01` ([#15](https://github.com/honest-honeypot/staynow/issues/15)) відкликано: модуль відповідає SRS-1.1, а очікуване значення в попередній версії тесту було взято з Javadoc модуля | Оліневич Б. (СМ) |
| BL-40 | `PriceCalculator.seasonFactor` | Високий сезон `1.30` (01.06–31.08, 20.12–10.01); низький `0.80` (лютий, березень, листопад); звичайний `1.00`. Межі: 31.05/01.06, 31.08/01.09, 19.12/20.12, 10.01/11.01, 01.02, 31.03, 01.11, 01.04 | `PriceCalculatorTest` (Журавський В.): `highSeasonShouldHaveFactor130`; (Вориняк В.): `seasonFactorBoundariesFollowSrs` | Passed | Оліневич Б. (СМ) |
| BL-50 | `PriceCalculator.nightPrice`, `total` | Вартість ночі = тариф × сезон × `1.15` для вихідної ночі, округлення `HALF_UP` до 2 знаків; знижка `10%` за `nights >= 7` (межі: `6, 7` ночей); недодатний тариф або `checkOut <= checkIn` → `IllegalArgumentException` | `PriceCalculatorTest` (Журавський В.): `sevenNightsShouldGetDiscount`; (Вориняк В.): `nightPriceRoundsHalfUpToKopecks`, `invalidRateOrIntervalThrowsIllegalArgumentException`; `BoundaryValuesTest` (Валюх А.): `discountBoundaryAtSixAndSevenNights`; `ExampleTest`: `twoWeekdayNightsRegularSeason` | Частково Failed: `BUG-06` ([#24](https://github.com/honest-honeypot/staynow/issues/24), `nightPrice` округлює `RoundingMode.DOWN` замість `HALF_UP`: 100.03 × 1.30 = 130.0390 → 130.03 замість 130.04) | Оліневич Б. (СМ) |
| BL-60 | `Availability.cancellationFee`, `refund` | Штраф: `>=7` днів → `0.00`; `3..6` днів → `50%`; `<3` днів → `100%`; межі днів: `0, 1, 2, 3, 4, 6, 7, 8, 30`; округлення `HALF_UP`; `total = 0.00` | `AvailabilityTest` (Оніщук М.): `cancellationFeeFreeAtSevenOrMoreDays`, `cancellationFeeHalfBetweenThreeAndSixDays`, `cancellationFeeFullLessThanThreeDays`, `cancellationFeeAndRefundRoundedHalfUp`, `refundMatchesTotalMinusFeeAcrossTiers`, `zeroTotalReturnsZeroFeeAndRefund`, `negativeOrNullTotalThrowsIllegalArgumentException`; `BoundaryValuesTest` (Валюх А.): `cancellationFeeBoundariesAreValidated` | Частково Failed: `BUG-05` ([#19](https://github.com/honest-honeypot/staynow/issues/19), за рівно 7 днів утримує 50% замість `0.00`) | Оліневич Б. (СМ) |
| BL-70 | `Availability.isAvailable`, `book` | Напіввідкритий інтервал `[checkIn, checkOut)`: виїзд у день заїзду іншого гостя дозволено; перетин дат заборонено; бронювання зайнятого номера → `IllegalStateException` | `AvailabilityTest` (Оліневич Б.): `roomIsAvailableWithoutBookings`, `roomIsUnavailableWhenDatesOverlap`, `roomIsAvailableWhenPreviousCheckOutEqualsNewCheckIn`; (Вориняк В.): `bookingOccupiedRoomThrowsIllegalStateException` | Частково Failed: `BUG-02` ([#16](https://github.com/honest-honeypot/staynow/issues/16), `isAvailable` повертає `false` на стику дат) | Журавський В. (КТ), 03.12.2026 |
| BL-80 | `Availability.cancellationFee`, `refund` (делеговано до `BL-60`) | За SRS v1.1 дублювання алгоритму усунуто: розрахунок утриманих коштів виконується за правилами `BL-60` (окремого методу в модулі v1 немає) | Покрито тестами `BL-60` у `AvailabilityTest` (Оніщук М.) та `BoundaryValuesTest` (Валюх А.) | Покрито через `BL-60` (див. `BUG-05`, [#19](https://github.com/honest-honeypot/staynow/issues/19)) | Оліневич Б. (СМ) |

## Простежуваність UI-тестів

Кожен UI-тест прив'язано до тест-кейсу спринта 3; кроки, локатори й очікування — у [`ui-scenarios.md`](ui-scenarios.md).

| Вимога SRS | Кейс С3 | Тест-клас і метод (автор) | Статус на demo |
|---|---|---|---|
| GUI-10 | TC-002 | `HomeAndContactUiTest` (Оніщук М.): `roomsNavigationShowsOurRoomsSection` | passed |
| GUI-70 | TC-036 | `HomeAndContactUiTest`: `adminLinkOpensLoginPage` (крок 1); `AdminAuthUiTest`: `adminLoginPageDisplaysExpectedFieldsAndAttributes` (кроки 2–3) | passed |
| F-20 | TC-004 | `HomeAndContactUiTest`: `roomCardsDisplayTypesAndBookNowLinks` | passed |
| F-50 | TC-012 | `HomeAndContactUiTest`: `bookNowTransfersDatesToReservationUrl` (кроки 1–3) | passed частково: кейс failed на demo через `BUG-001` спринта 3 |
| F-70, GUI-85 | TC-018 | `HomeAndContactUiTest`: `contactFormContainsAllRequiredFieldsAndSubmit` (крок 2), `contactFormAcceptsMinimalValidInputAndShowsThanks` (кроки 3–4) | passed |
| F-70 | TC-020 | `HomeAndContactUiTest`: `contactFormRejectsFourCharSubject` | passed |
| F-70 | TC-021, TC-025 | `HomeAndContactUiTest`: `contactFormAcceptsMinimalValidInputAndShowsThanks` | passed |
| GUI-70 | TC-034 | `AdminAuthUiTest`: `invalidPasswordShowsErrorAndBlocksAccess` | passed частково: позначення полів помилковими — `BUG-011` спринта 3 |
| F-80 | TC-033 | `AdminAuthUiTest`: `validAdminLoginOpensAdminPanel` | passed |
| F-85 | TC-038 | `AdminAuthUiTest`: `logoutEndsAdminSession` | passed |

## Code review тест-класів (чек-лист §5.3)

| Тест-клас | Автор | Рецензент | Дата | Результат |
|---|---|---|---|---|
| `BookingValidatorTest` | Вориняк В. | Оліневич Б. (СМ) | 29.11.2026 | 8/8; після рев'ю чернетки додано ID звітів над червоними тестами |
| `PriceCalculatorTest` | Журавський В., Вориняк В. | Оліневич Б. (СМ) | 03.12.2026 | 8/8 після правок: `@DisplayName` з ID вимог, межі сезонів, винятки, BL-30 за SRS-1.1 |
| `AvailabilityTest` | Оніщук М. (BL-60), Оліневич Б. (BL-70) | BL-60 — Оліневич Б. (СМ), BL-70 — Журавський В. (КТ) | 03.12.2026 | 8/8 після правок: ID звітів і тест `book` на `IllegalStateException` |
| `BoundaryValuesTest` | Валюх А. | Оліневич Б. (СМ) | 03.12.2026 | 8/8 після правок: ID звітів над червоними параметрами |
| `AdminAuthUiTest` | Оніщук М. | Оліневич Б. (СМ) | 03.12.2026 | 8/8: явні очікування, власний браузер на тест; крок 3 TC-038 перевіряє `/admin/rooms` |
| `HomeAndContactUiTest` | Оніщук М. | Оліневич Б. (СМ) | 03.12.2026 | 8/8: TC-002 перевіряє склад шапки, решта методів прив'язана до кейсів С3 |

Перелік зауважень і виправлень — [`../../docs/sprint4/code-review.md`](../../docs/sprint4/code-review.md).
