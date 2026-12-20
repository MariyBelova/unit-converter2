import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit-тесты чистых методов конвертера.
 * Класс Converter лежит в пакете по умолчанию — тесты лежат там же,
 * чтобы иметь доступ к package-private методам.
 */
public class ConverterTest {

    // ---------- температура ----------

    @Test
    void temperatureIdentityC() {
        assertEquals(25.0, Converter.convertTemperature(25.0, 'C', 'C'), 1e-9);
    }

    @Test
    void celsiusToKelvin() {
        assertEquals(373.15, Converter.convertTemperature(100.0, 'C', 'K'), 1e-9);
    }

    @Test
    void kelvinToCelsius() {
        assertEquals(100.0, Converter.convertTemperature(373.15, 'K', 'C'), 1e-9);
    }

    @Test
    void celsiusToFahrenheit() {
        assertEquals(212.0, Converter.convertTemperature(100.0, 'C', 'F'), 1e-9);
    }

    @Test
    void fahrenheitToCelsius() {
        assertEquals(0.0, Converter.convertTemperature(32.0, 'F', 'C'), 1e-9);
    }

    @Test
    void fahrenheitToKelvin() {
        assertEquals(273.15, Converter.convertTemperature(32.0, 'F', 'K'), 1e-9);
    }

    @Test
    void absoluteZeroKelvinToCelsius() {
        assertEquals(-273.15, Converter.convertTemperature(0.0, 'K', 'C'), 1e-9);
    }

    @Test
    void unknownTemperatureUnitGivesNaN() {
        assertTrue(Double.isNaN(Converter.convertTemperature(1.0, 'X', 'C')));
        assertTrue(Double.isNaN(Converter.convertTemperature(1.0, 'C', 'X')));
    }

    // ---------- длина ----------

    @Test
    void lengthIdentityM() {
        assertEquals(5.0, Converter.convertLength(5.0, "m", "m"), 1e-9);
    }

    @Test
    void metersToKilometers() {
        assertEquals(0.01, Converter.convertLength(10.0, "m", "km"), 1e-9);
    }

    @Test
    void kilometersToMeters() {
        assertEquals(10000.0, Converter.convertLength(10.0, "km", "m"), 1e-9);
    }

    @Test
    void feetToMeters() {
        assertEquals(0.3048, Converter.convertLength(1.0, "ft", "m"), 1e-9);
    }

    @Test
    void milesToMeters() {
        assertEquals(1609.344, Converter.convertLength(1.0, "mi", "m"), 1e-9);
    }

    @Test
    void inchesToMeters() {
        assertEquals(0.0254, Converter.convertLength(1.0, "in", "m"), 1e-9);
    }

    @Test
    void metersToMilesRoundsToTwoDecimals() {
        double raw = Converter.convertLength(56585.0, "m", "mi");
        double rounded = Math.round(raw * 100.0) / 100.0;
        assertEquals(35.16, rounded, 1e-9);
    }

    @Test
    void unknownLengthUnitGivesNaN() {
        assertTrue(Double.isNaN(Converter.convertLength(1.0, "yard", "m")));
        assertTrue(Double.isNaN(Converter.convertLength(1.0, "m", "cm")));
    }

    // ---------- разбор числа ----------

    @Test
    void parseSimpleInteger() {
        assertEquals(123.0, Converter.parseNumber("123"), 1e-9);
        assertEquals(123.0, Converter.parseNumber("  123  "), 1e-9);
    }

    @Test
    void parseDecimalWithDot() {
        assertEquals(3.14, Converter.parseNumber("3.14"), 1e-9);
    }

    @Test
    void parseCommaAsDecimalSeparator() {
        assertEquals(3.5, Converter.parseNumber("3,5"), 1e-9);
        assertEquals(-0.25, Converter.parseNumber("-0,25"), 1e-9);
    }

    @Test
    void parseNegative() {
        assertEquals(-40.0, Converter.parseNumber("-40"), 1e-9);
    }

    @Test
    void parseTwoDotsIsNaN() {
        assertTrue(Double.isNaN(Converter.parseNumber("1.2.3")));
    }

    @Test
    void parseLettersIsNaN() {
        assertTrue(Double.isNaN(Converter.parseNumber("abc")));
    }

    @Test
    void parseEmptyIsNaN() {
        assertTrue(Double.isNaN(Converter.parseNumber("")));
        assertTrue(Double.isNaN(Converter.parseNumber("   ")));
    }
}
