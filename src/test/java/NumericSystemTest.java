import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

import java.util.stream.Stream;

import calculator.NumericSystem;

public class NumericSystemTest {

    private static Stream<Arguments> numericSystemAndTheirCodes() {
        return Stream.of(
                Arguments.of(
                        NumericSystem.BINARY,
                        new String("BIN")),
                Arguments.of(
                        NumericSystem.OCTAL,
                        new String("OCT")),
                Arguments.of(
                        NumericSystem.DECIMAL,
                        new String("DEC")),
                Arguments.of(
                        NumericSystem.HEXADECIMAL,
                        new String("HEX")));
    }

    @ParameterizedTest
    @MethodSource("numericSystemAndTheirCodes")
    public void numericSystemCode(NumericSystem nSystem, String expectedCode) {
        String actualCode = nSystem.code();
        assertEquals(expectedCode, actualCode);
    }
}
