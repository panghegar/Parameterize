import static org.junit.jupiter.api.Assertions.assertEquals;

import org.example.TemperatureConverter;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import java.util.stream.Stream;

public class TemperatureConverterTest {

    // 1. Menggunakan @ValueSource untuk satu parameter
    @ParameterizedTest
    @ValueSource(doubles = {0, 100, -40, 37})
    void testCelsiusToFahrenheitWithValueSource(double celsius) {
        double expected = (celsius * 9 / 5) + 32;
        assertEquals(expected, TemperatureConverter.celsiusToFahrenheit(celsius), 0.01);
    }

    // 2. Menggunakan @CsvSource untuk banyak parameter
    @ParameterizedTest
    @CsvSource({
            "0, 32",
            "100, 212",
            "-40, -40",
            "37, 98.6"
    })
    void testCelsiusToFahrenheitWithCsvSource(double celsius, double expectedFahrenheit) {
        assertEquals(expectedFahrenheit, TemperatureConverter.celsiusToFahrenheit(celsius), 0.01);
    }

    // 3. Menggunakan @CsvFileSource untuk membaca data dari file CSV
    @ParameterizedTest
    @CsvFileSource(resources = "/temperature_data.csv", numLinesToSkip = 1)
    void testFahrenheitToCelsiusWithCsvFileSource(double fahrenheit, double expectedCelsius) {
        assertEquals(expectedCelsius, TemperatureConverter.fahrenheitToCelsius(fahrenheit), 0.01);
    }

    // 4. Menggunakan @MethodSource untuk menyediakan data dari metode
    static Stream<Arguments> provideCelsiusToKelvinData() {
        return Stream.of(
                Arguments.of(0, 273.15),
                Arguments.of(100, 373.15),
                Arguments.of(-273.15, 0)
        );
    }

    @ParameterizedTest
    @MethodSource("provideCelsiusToKelvinData")
    void testCelsiusToKelvinWithMethodSource(double celsius, double expectedKelvin) {
        assertEquals(expectedKelvin, TemperatureConverter.celsiusToKelvin(celsius), 0.01);
    }

    // 5. Menggunakan @ArgumentsSource untuk data dari custom class
    static class KelvinToCelsiusProvider implements ArgumentsProvider {
        @Override
        public Stream<Arguments> provideArguments(ExtensionContext context) {
            return Stream.of(
                    Arguments.of(273.15, 0),
                    Arguments.of(373.15, 100),
                    Arguments.of(0, -273.15)
            );
        }
    }

    @ParameterizedTest
    @ArgumentsSource(KelvinToCelsiusProvider.class)
    void testKelvinToCelsiusWithArgumentsSource(double kelvin, double expectedCelsius) {
        assertEquals(expectedCelsius, TemperatureConverter.kelvinToCelsius(kelvin), 0.01);
    }
}
