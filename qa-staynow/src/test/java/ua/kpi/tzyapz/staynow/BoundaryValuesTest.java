package ua.kpi.tzyapz.staynow;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Модульні тести для перевірки граничних значень бізнес-логіки StayNow (BL-10, BL-50, BL-60).
 * Автор: Валюх Артем (Аудитор-опонент).
 */
@Tag("unit")
@DisplayName("StayNow: граничні значення (BL-10, BL-50, BL-60)")
class BoundaryValuesTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 6, 10);

    private BookingValidator bookingValidator;
    private PriceCalculator priceCalculator;
    private Availability availability;

    @BeforeEach
    void setUp() {
        bookingValidator = new BookingValidator();
        priceCalculator = new PriceCalculator();
        availability = new Availability();
    }

    // Падає на модулі v1 (зсув -1): дефект BUG-04 (Issue #18) — минула дата заїзду приймається
    @ParameterizedTest(name = "BL-10: зсув дати заїзду={0} днів, допустимо={1}")
    @CsvSource({
            "-1, false",
            "0, true",
            "1, true"
    })
    @DisplayName("BL-10: перевірка граничних умов дати заїзду відносно today")
    void bookingDateBoundariesAreValidated(int dayOffset, boolean expectedValid) {
        // Arrange
        LocalDate checkIn = TODAY.plusDays(dayOffset);
        LocalDate checkOut = checkIn.plusDays(2);

        // Act
        List<BookingError> errors = bookingValidator.validate(checkIn, checkOut, 1, 2, TODAY);

        // Assert
        assertEquals(expectedValid, errors.isEmpty(),
                "Для checkIn=" + checkIn + " при today=" + TODAY + " отримано помилки: " + errors);
    }

    @ParameterizedTest(name = "BL-50: поріг знижки при {0} ночах -> {1}")
    @CsvSource({
            "6, 630.00", // 4 будні (400) + 2 вихідні (230) = 630.00 (без знижки)
            "7, 657.00"  // (5 буднів (500) + 2 вихідні (230)) * 0.90 = 657.00
    })
    @DisplayName("BL-50: перевірка переходу між 6 та 7 ночами проживання")
    void discountBoundaryAtSixAndSevenNights(int nights, String expectedTotal) {
        // Arrange
        BigDecimal baseRate = new BigDecimal("100.00");
        LocalDate checkIn = LocalDate.of(2026, 4, 10); // п'ятниця, звичайний сезон
        LocalDate checkOut = checkIn.plusDays(nights);

        // Act
        BigDecimal actual = priceCalculator.total(baseRate, checkIn, checkOut);

        // Assert
        assertEquals(new BigDecimal(expectedTotal), actual,
                "Розрахунок вартості для " + nights + " ночей не відповідає BL-50");
    }

    // Падає на модулі v1 (7 днів): дефект BUG-05 (Issue #19) — утримується 50 % замість 0.00
    @ParameterizedTest(name = "BL-60: скасування за {0} днів до заїзду -> штраф {1}")
    @CsvSource({
            "2, 1000.00",
            "3, 500.00",
            "6, 500.00",
            "7, 0.00"
    })
    @DisplayName("BL-60: перевірка порогів скасування за 2, 3, 6 та 7 днів")
    void cancellationFeeBoundariesAreValidated(int daysBeforeCheckIn, String expectedFee) {
        // Arrange
        BigDecimal total = new BigDecimal("1000.00");

        // Act
        BigDecimal actualFee = availability.cancellationFee(total, daysBeforeCheckIn);

        // Assert
        assertEquals(new BigDecimal(expectedFee), actualFee,
                "Штраф за " + daysBeforeCheckIn + " днів не відповідає BL-60");
    }
}
