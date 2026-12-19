import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import calculator.Number;
import calculator.NumericSystem;
import calculator.WordSize;

import java.util.stream.Stream;

public class NumbersTest {

    private static Stream<Arguments> representationArgumentsSource() {
        return Stream.of(
                Arguments.of(
                        (long) 17,
                        WordSize.BYTE,
                        NumericSystem.BINARY,
                        new String("0001 0001")));
    }

    @ParameterizedTest
    @MethodSource("representationArgumentsSource")
    public void representation(long val, WordSize wordSize, NumericSystem numericSystem, String expected) {

        Number num = new Number(val, wordSize);
        String actual = num.represent(numericSystem);

        assertEquals(expected, actual);
    }
}
