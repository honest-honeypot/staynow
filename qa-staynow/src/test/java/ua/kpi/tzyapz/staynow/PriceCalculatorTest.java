package ua.kpi.tzyapz.staynow;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Юніт-тести вимог BL-30 (вихідні ночі), BL-40 (сезонні коефіцієнти) і BL-50 (вартість).
 * Очікувані значення взяті з docs/sprint2/SRS-1.1.md, розділ 5.
 * Автори: Журавський Владислав (BL-30, BL-40, BL-50), Вориняк Василь (межі сезонів,
 * округлення та винятки — додано за рев'ю чернетки).
 */
@Tag("unit")
@DisplayName("PriceCalculator — вихідні ночі, сезони і вартість (BL-30, BL-40, BL-50)")
public class PriceCalculatorTest {

    private final PriceCalculator calculator = new PriceCalculator();

    @Test
    @DisplayName("BL-40: високий сезон у липні має коефіцієнт 1.30")
    void highSeasonShouldHaveFactor130() {
        // Arrange
        LocalDate date = LocalDate.of(2026, 7, 15);

        // Act
        BigDecimal actual = calculator.seasonFactor(date);

        // Assert
        assertEquals(new BigDecimal("1.30"), actual,
                "За BL-40 липень належить до високого сезону");
    }

    @ParameterizedTest(name = "BL-40: {0} -> коефіцієнт {1}")
    @CsvSource({
            "2026-05-31, 1.00",
            "2026-06-01, 1.30",
            "2026-08-31, 1.30",
            "2026-09-01, 1.00",
            "2026-12-19, 1.00",
            "2026-12-20, 1.30",
            "2026-01-10, 1.30",
            "2026-01-11, 1.00",
            "2026-02-01, 0.80",
            "2026-03-31, 0.80",
            "2026-11-01, 0.80",
            "2026-04-01, 1.00"
    })
    @DisplayName("BL-40: межі високого (01.06–31.08, 20.12–10.01) і низького (лютий, березень, листопад) сезонів")
    void seasonFactorBoundariesFollowSrs(LocalDate night, String expectedFactor) {
        // Act
        BigDecimal actual = calculator.seasonFactor(night);

        // Assert
        assertEquals(new BigDecimal(expectedFactor), actual,
                "За BL-40 для " + night + " очікується коефіцієнт " + expectedFactor);
    }

    @ParameterizedTest(name = "BL-30: ніч, що починається {0} ({1}) — вихідна: {2}")
    @CsvSource({
            "2026-11-20, пʼятниця, false",
            "2026-11-21, субота, true",
            "2026-11-22, неділя, true",
            "2026-11-23, понеділок, false"
    })
    @DisplayName("BL-30: вихідними є ночі з суботи на неділю та з неділі на понеділок")
    void weekendNightsAreSaturdayAndSundayNights(LocalDate night, String dayName, boolean expected) {
        // Act
        boolean actual = calculator.isWeekendNight(night);

        // Assert
        assertEquals(expected, actual,
                "За BL-30 (SRS-1.1) вихідні — ночі з суботи на неділю та з неділі на понеділок; "
                        + night + " — " + dayName);
    }

    @Test
    @DisplayName("BL-50: знижка 10 % застосовується від 7 ночей проживання")
    void sevenNightsShouldGetDiscount() {
        // Arrange
        BigDecimal baseRate = new BigDecimal("100.00");
        LocalDate checkIn = LocalDate.of(2026, 4, 6);
        LocalDate checkOut = LocalDate.of(2026, 4, 13);

        // Act
        BigDecimal actual = calculator.total(baseRate, checkIn, checkOut);

        // Assert
        // 5 звичайних ночей: 500.00; 2 вихідні ночі: 230.00; (500 + 230) * 0.90 = 657.00
        assertEquals(new BigDecimal("657.00"), actual,
                "За 7 ночей повинна застосовуватися знижка 10 %");
    }

    // Падає на модулі v1: дефект BUG-06 (Issue #24) — nightPrice округлює RoundingMode.DOWN замість HALF_UP
    @Test
    @DisplayName("BL-50: вартість ночі округлюється HALF_UP до двох знаків")
    void nightPriceRoundsHalfUpToKopecks() {
        // Arrange
        BigDecimal baseRate = new BigDecimal("100.03");
        LocalDate night = LocalDate.of(2026, 6, 10); // середа, високий сезон: 100.03 * 1.30 = 130.0390

        // Act
        BigDecimal actual = calculator.nightPrice(baseRate, night);

        // Assert
        assertEquals(new BigDecimal("130.04"), actual,
                "За BL-50 вартість ночі округлюється HALF_UP, тобто 130.0390 -> 130.04");
    }

    @Test
    @DisplayName("BL-50: недодатний тариф або виїзд не пізніший за заїзд кидають IllegalArgumentException")
    void invalidRateOrIntervalThrowsIllegalArgumentException() {
        // Arrange
        LocalDate checkIn = LocalDate.of(2026, 4, 6);
        LocalDate checkOut = checkIn.plusDays(2);

        // Assert
        assertAll("Некоректні аргументи розрахунку вартості",
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.total(BigDecimal.ZERO, checkIn, checkOut)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.total(new BigDecimal("-50.00"), checkIn, checkOut)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.total(new BigDecimal("100.00"), checkIn, checkIn)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> calculator.nightPrice(null, checkIn))
        );
    }
}
