# UI-сценарії для автоматизації Selenium WebDriver

**Автор:** Вориняк Василь (Тест-аналітик)  
**Джерело:** `docs/sprint3/test-cases.xlsx`, `docs/sprint2/SRS-1.1.md`  
**Demo-застосунок:** `https://automationintesting.online`

Ідентифікатори кейсів і вимог наведені за фінальною версією `test-cases.xlsx` спринта 3.

| ID кейсу (S3) | Вимога SRS | Сценарій | Кроки та локатори | Явне очікування (`WebDriverWait`) | Тест-клас і метод |
|---|---|---|---|---|---|
| TC-002 | GUI-10 | Посилання «Rooms» у шапці відкриває секцію номерів | Відкрити `/`, клікнути `a.nav-link[href*='#rooms']`, перевірити видимість секції номерів | `visibilityOfElementLocated(By.cssSelector("a.nav-link[href*='#rooms']"))` і заголовка `Our Rooms` | `HomeAndContactUiTest#roomsNavigationShowsOurRoomsSection` |
| TC-002 | GUI-10 | Посилання «Admin» у шапці веде на сторінку входу | Відкрити `/`, клікнути `a.nav-link[href='/admin']`, перевірити URL `/admin` та форму входу | `urlContains("/admin")` та `visibilityOfElementLocated(By.id("username"))` | `HomeAndContactUiTest#adminLinkOpensLoginPage` |
| TC-004 | F-20 | Картки номерів у «Our Rooms» містять типи та «Book now» | Відкрити `/`, знайти картки `h5.card-title` (`Single`, `Double`, `Suite`) та посилання `a[href*='/reservation/']` | `numberOfElementsToBeMoreThan(By.cssSelector("a[href*='/reservation/']"), 0)` | `HomeAndContactUiTest#roomCardsDisplayTypesAndBookNowLinks` |
| TC-004 | F-20 | Клік «Book now» переносить дати `checkin`/`checkout` у URL номера | Відкрити `/`, клікнути перше посилання `a[href*='/reservation/']`, перевірити URL | `urlContains("/reservation/")` | `HomeAndContactUiTest#bookNowTransfersDatesToReservationUrl` |
| TC-018 | F-70, GUI-85 | Контактна форма містить 5 полів і кнопку «Submit» | Відкрити `/`, перевірити наявність `#name`, `#email`, `#phone`, `#subject`, `#description` і кнопки `Submit` | `visibilityOfElementLocated(By.id("name"))` | `HomeAndContactUiTest#contactFormContainsAllRequiredFieldsAndSubmit` |
| TC-020 | F-70 | Контактна форма відхиляє тему з 4 символів (`ABCD`) | Заповнити `#name`, `#email`, `#phone`, `#subject`=`ABCD`, `#description`=`M`×20, натиснути `Submit` | `visibilityOfElementLocated(By.cssSelector(".alert.alert-danger"))` | `HomeAndContactUiTest#contactFormRejectsFourCharSubject` |
| TC-021 | F-70, GUI-85 | Контактна форма приймає мінімальні валідні дані: тема 5 символів (TC-021) і повідомлення 20 символів (TC-025) | Заповнити `#name`=`Test Guest`, `#email`, `#phone`, `#subject`=`ABCDE`, `#description`=`M`×20, натиснути `Submit` | `invisibilityOfElementLocated(By.id("subject"))` та поява тексту подяки | `HomeAndContactUiTest#contactFormAcceptsMinimalValidInputAndShowsThanks` |
| TC-036 | GUI-70 | Сторінка входу адміністратора має поля, placeholder-и та «Front Page» | Відкрити `/admin`, перевірити заголовок `Login`, `#username`, `#password` (`type=password`), `#doLogin`, `#frontPageLink` | `visibilityOfElementLocated(By.id("username"))` | `AdminAuthUiTest#adminLoginPageDisplaysExpectedFieldsAndAttributes` |
| TC-034 | GUI-70 | Хибний пароль відхиляє вхід адміністратора | На `/admin` ввести `admin` / `wrong-password-1`, клікнути `#doLogin`, перевірити `.alert.alert-danger` і що доступу немає | `visibilityOfElementLocated(By.cssSelector(".alert.alert-danger"))` | `AdminAuthUiTest#invalidPasswordShowsErrorAndBlocksAccess` |
| TC-033 | F-80 | Успішний вхід адміністратора (`admin`/`password`) | На `/admin` ввести `admin` / `password`, клікнути `#doLogin`, перевірити вхід в адмінпанель | `invisibilityOfElementLocated(By.id("doLogin"))` | `AdminAuthUiTest#validAdminLoginOpensAdminPanel` |
| TC-038 | F-85 | Після виходу сторінки адмінпанелі недоступні без повторного входу | Увійти як `admin`/`password`, натиснути `Logout`, знову відкрити `/admin` і перевірити появу форми входу | `invisibilityOfElementLocated(By.id("doLogin"))` → клік `Logout` → `visibilityOfElementLocated(By.id("doLogin"))` | `AdminAuthUiTest#logoutEndsAdminSession` |

## Межі автоматизованого покриття

- **TC-034** у спринті 3 має статус failed через дефект demo BUG-011: поля форми входу не позначаються як помилкові. Автотест перевіряє частину вимоги GUI-70, яка працює — банер «Invalid credentials» і відсутність доступу, — тому проходить стабільно.
- **TC-037** (після «Logout» відкривається сторінка входу) не автоматизовано: у спринті 3 кейс failed через дефект demo BUG-010. Замість нього автоматизовано TC-038 — недоступність сторінок адмінпанелі без повторного входу.
- Кейси сторінки номера і форми бронювання (TC-012 … TC-017) не автоматизовані: у спринті 3 вони failed або blocked через дефект demo BUG-001 (`GET /api/room/{id}` повертає 500). Автотест `bookNowTransfersDatesToReservationUrl` перевіряє лише перенесення дат у URL, не відкриття самої сторінки.
- Записані у Selenium IDE сценарії (`selenium-ide/staynow.side`) відповідають TC-036 (сторінка входу адміністратора) і TC-019 (надсилання порожньої контактної форми).
