# UI-сценарії для автоматизації Selenium WebDriver

**Автор:** Вориняк Василь (Тест-аналітик)  
**Джерело:** `docs/sprint3/test-cases.xlsx`, `docs/sprint2/SRS-1.1.md`  
**Demo-застосунок:** `https://automationintesting.online`  
**Оновлено:** 03.12.2026 за рев'ю чернетки — прив'язку кожного методу звірено з кроками кейсів спринта 3

Ідентифікатори кейсів і вимог наведені за фінальною версією `test-cases.xlsx` спринта 3. Там, де автотест
перевіряє частину кейсу, у стовпці «ID кейсу» зазначено номер кроку.

| ID кейсу (S3) | Вимога SRS | Сценарій | Кроки та локатори | Явне очікування (`WebDriverWait`) | Тест-клас і метод |
|---|---|---|---|---|---|
| TC-002 | GUI-10 | Шапка містить назву готелю ліворуч і шість посилань праворуч; «Rooms» відкриває секцію номерів | Відкрити `/`, прочитати `a.navbar-brand` і перелік `a.nav-link`, клікнути `a.nav-link[href*='#rooms']` | `elementToBeClickable(By.cssSelector("a.nav-link[href*='#rooms']"))` і `visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Our Rooms']"))` | `HomeAndContactUiTest#roomsNavigationShowsOurRoomsSection` |
| TC-036, крок 1 | GUI-70 | Посилання «Admin» у шапці відкриває сторінку входу | Відкрити `/`, клікнути `a.nav-link[href='/admin']`, перевірити URL `/admin` і форму входу | `urlContains("/admin")` та `visibilityOfElementLocated(By.id("username"))` | `HomeAndContactUiTest#adminLinkOpensLoginPage` |
| TC-004 | F-20 | Картки номерів у «Our Rooms» містять типи та «Book now» | Відкрити `/`, знайти картки `h5.card-title` (`Single`, `Double`, `Suite`) та посилання `a[href*='/reservation/']` | `numberOfElementsToBeMoreThan(By.cssSelector("a[href*='/reservation/']"), 0)` | `HomeAndContactUiTest#roomCardsDisplayTypesAndBookNowLinks` |
| TC-012, кроки 1–3 | F-50 | Клік «Book now» відкриває сторінку номера і переносить `checkin`/`checkout` у URL | Відкрити `/`, клікнути перше посилання `a[href*='/reservation/']`, перевірити URL і параметри | `urlContains("/reservation/")` | `HomeAndContactUiTest#bookNowTransfersDatesToReservationUrl` |
| TC-018, крок 2 | F-70, GUI-85 | Контактна форма містить 5 полів і кнопку «Submit» | Відкрити `/`, перевірити наявність `#name`, `#email`, `#phone`, `#subject`, `#description` і кнопки `Submit` | `visibilityOfElementLocated(By.id("name"))` | `HomeAndContactUiTest#contactFormContainsAllRequiredFieldsAndSubmit` |
| TC-020 | F-70 | Контактна форма відхиляє тему з 4 символів (`ABCD`) | Заповнити `#name`, `#email`, `#phone`, `#subject`=`ABCD`, `#description`=`M`×20, натиснути `Submit` | `visibilityOfElementLocated(By.cssSelector(".alert.alert-danger"))` | `HomeAndContactUiTest#contactFormRejectsFourCharSubject` |
| TC-021, TC-025 (і TC-018, кроки 3–4) | F-70, GUI-85 | Мінімальні валідні дані: тема 5 символів і повідомлення 20 символів — форму замінює подяка | Заповнити `#name`=`Test Guest`, `#email`, `#phone`, `#subject`=`ABCDE`, `#description`=`M`×20, натиснути `Submit` | `invisibilityOfElementLocated(By.id("subject"))` та поява тексту подяки з іменем і темою | `HomeAndContactUiTest#contactFormAcceptsMinimalValidInputAndShowsThanks` |
| TC-036, кроки 2–3 | GUI-70 | Сторінка входу має заголовок, підписи, placeholder-и, маскування пароля та «Front Page» | Відкрити `/admin`, перевірити заголовок `Login`, `#username`, `#password` (`type=password`), `#doLogin`, `#frontPageLink` | `visibilityOfElementLocated(By.id("username"))` | `AdminAuthUiTest#adminLoginPageDisplaysExpectedFieldsAndAttributes` |
| TC-034 | GUI-70 | Хибний пароль відхиляє вхід адміністратора | На `/admin` ввести `admin` / `wrong-password-1`, клікнути `#doLogin`, перевірити `.alert.alert-danger` і що розділи адмінпанелі не відкрилися | `visibilityOfElementLocated(By.cssSelector(".alert.alert-danger"))` | `AdminAuthUiTest#invalidPasswordShowsErrorAndBlocksAccess` |
| TC-033 | F-80 | Успішний вхід адміністратора (`admin`/`password`) | На `/admin` ввести `admin` / `password`, клікнути `#doLogin`, перевірити вхід в адмінпанель | `invisibilityOfElementLocated(By.id("doLogin"))` | `AdminAuthUiTest#validAdminLoginOpensAdminPanel` |
| TC-038 | F-85 | Після виходу сторінка `/admin/rooms` недоступна без повторного входу | Увійти як `admin`/`password`, натиснути `Logout`, відкрити `/admin/rooms`, перевірити форму входу і відсутність форми керування номерами | `visibilityOfElementLocated(By.id("doLogin"))` після `driver.get(ADMIN_URL + "/rooms")` | `AdminAuthUiTest#logoutEndsAdminSession` |

Разом: **11 UI-тестів** при нормативі ≥8 для команди з п'яти осіб; кожен метод прив'язаний до кейсу спринта 3
або до його конкретного кроку.

## Межі автоматизованого покриття

- **TC-036** у Run 1 спринта 3 має статус failed через дефект demo `BUG-009`: на сторінці входу показано кнопку
  «Logout» до автентифікації. Автотести перевіряють ту частину GUI-70, яка працює (заголовок, підписи,
  placeholder-и, маскування пароля, «Front Page»); наявність зайвої кнопки «Logout» лишається за ручним
  кейсом, бо дефект demo відкритий і виправляє його не команда.
- **TC-034** у спринті 3 теж failed — через дефект demo `BUG-011`: поля форми входу не позначаються як
  помилкові. Автотест перевіряє банер «Invalid credentials» і відсутність доступу, тому проходить стабільно.
- **TC-012** (сторінка номера) у спринті 3 failed через дефект demo `BUG-001`: `GET /api/room/{id}` повертає
  500. Автотест перевіряє лише кроки 1–3 — перехід і перенесення дат у URL, — а не вміст сторінки номера.
- **TC-037** (після «Logout» відкривається сторінка входу) не автоматизовано: у спринті 3 кейс failed через
  дефект demo `BUG-010`. Замість нього автоматизовано TC-038 — недоступність сторінок адмінпанелі без
  повторного входу.
- Кейси форми бронювання (TC-013 … TC-017) не автоматизовані: у спринті 3 вони blocked через `BUG-001`.
- Записані у Selenium IDE сценарії (`selenium-ide/staynow.side`) відповідають TC-036 (сторінка входу
  адміністратора) і TC-019 (надсилання порожньої контактної форми).

## Етика роботи з публічним demo (§5.4 методички спринта 3)

Тест `contactFormAcceptsMinimalValidInputAndShowsThanks` надсилає повідомлення, тобто кожен прогін
залишає на публічному demo один запис. Дані вигадані (`Test Guest`, `qa.staynow.s3@example.com`, тема
`ABCDE`), чужі дані не змінюються, навантажувальних прогонів немає: UI-набір запускається лише під час
перевірок і демонстрації. Решта UI-тестів працює в режимі читання або створює лише невдалі відправлення.
