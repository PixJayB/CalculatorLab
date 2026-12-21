import calculator.NumberImpl;
import calculator.NumericSystem;
import calculator.WordSize;
import calculator.BinaryOperation;
import calculator.Addition;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NumbersTest {
    static Stream<Arguments> representationArgumentsSource() {
        return Stream.of(
                Arguments.of(0L, WordSize.BYTE, NumericSystem.DECIMAL, "0"),
                Arguments.of(0L, WordSize.BYTE, NumericSystem.BINARY, "0000"),
                Arguments.of(17L, WordSize.BYTE, NumericSystem.BINARY, "0001 0001"),
                Arguments.of(-17L, WordSize.BYTE, NumericSystem.BINARY, "1110 1111"),
                Arguments.of(257L, WordSize.WORD, NumericSystem.BINARY, "0001 0000 0001"),
                Arguments.of(124L, WordSize.QWORD, NumericSystem.HEXADECIMAL, "7C"),
                Arguments.of(-1L, WordSize.BYTE, NumericSystem.HEXADECIMAL, "FF"),
                Arguments.of(64L, WordSize.WORD, NumericSystem.OCTAL, "100"),
                Arguments.of(576L, WordSize.WORD, NumericSystem.OCTAL, "1 100"),
                Arguments.of(123456L, WordSize.DWORD, NumericSystem.DECIMAL, "123 456"),
                Arguments.of(-42L, WordSize.BYTE, NumericSystem.DECIMAL, "-42"),
                Arguments.of(-24136L, WordSize.WORD, NumericSystem.DECIMAL, "-24 136"),
                Arguments.of(Long.MIN_VALUE, WordSize.QWORD, NumericSystem.DECIMAL, "-9 223 372 036 854 775 808"));
    }

    @ParameterizedTest
    @MethodSource("representationArgumentsSource")
    void representsNumberInRequestedSystem(long value, WordSize size, NumericSystem system, String expected) {
        assertEquals(expected, system.represent(new NumberImpl(value), size));
    }

    static Stream<Arguments> operationArgumentsSource() {
        return Stream.of(
                Arguments.of(new Addition(), WordSize.BYTE, 127L, 1L, -128L),
                Arguments.of(new Addition(), WordSize.BYTE, 3L, 2L, 5L));
    }

    @ParameterizedTest
    @MethodSource("operationArgumentsSource")
    void operation(BinaryOperation op, WordSize wSize, long lhs, long rhs, long result) {
        assertEquals(new NumberImpl(result, wSize),
                op.calculate(wSize, new NumberImpl(lhs, wSize), new NumberImpl(rhs, wSize)));
    }
}
