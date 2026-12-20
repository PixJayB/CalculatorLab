import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import calculator.NumericSystem;

public class NumericSystemTest {

    private static Stream<Arguments> numericSystemCodeArgumentsSource() {
        return Stream.of(
                Arguments.of(
                        NumericSystem.BINARY,
                        "BIN"),
                Arguments.of(
                        NumericSystem.OCTAL,
                        "OCT"),
                Arguments.of(
                        NumericSystem.DECIMAL,
                        "DEC"),
                Arguments.of(
                        NumericSystem.HEXADECIMAL,
                        "HEX"));
    }

    @ParameterizedTest
    @MethodSource("numericSystemCodeArgumentsSource")
    public void numericSystemCode(NumericSystem nSystem, String expectedCode) {
        String actualCode = nSystem.code();
        assertEquals(expectedCode, actualCode);
    }
}
