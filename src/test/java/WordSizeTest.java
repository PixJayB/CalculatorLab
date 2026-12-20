import calculator.NumberImpl;
import calculator.WordSize;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class WordSizeTest {
    static Stream<Arguments> sizesSource() {
        return Stream.of(
                Arguments.of(WordSize.BYTE, 8, Byte.MIN_VALUE, Byte.MAX_VALUE),
                Arguments.of(WordSize.WORD, 16, Short.MIN_VALUE, Short.MAX_VALUE),
                Arguments.of(WordSize.DWORD, 32, Integer.MIN_VALUE, Integer.MAX_VALUE),
                Arguments.of(WordSize.QWORD, 64, Long.MIN_VALUE, Long.MAX_VALUE)
        );
    }

    @ParameterizedTest
    @MethodSource("sizesSource")
    void wordSizeAndSignedBoundaries(WordSize size, int bits, long min, long max) {
        assertEquals(bits, size.value);
        assertEquals(min, new NumberImpl(min).trim(size).longValue());
        assertEquals(max, new NumberImpl(max).trim(size).longValue());
    }

    static Stream<Arguments> truncationSource() {
        return Stream.of(
                Arguments.of(128L, WordSize.BYTE, -128L),
                Arguments.of(255L, WordSize.BYTE, -1L),
                Arguments.of(256L, WordSize.BYTE, 0L),
                Arguments.of(-129L, WordSize.BYTE, 127L),
                Arguments.of(32768L, WordSize.WORD, -32768L),
                Arguments.of(65536L, WordSize.WORD, 0L),
                Arguments.of(2147483648L, WordSize.DWORD, -2147483648L),
                Arguments.of(4294967296L, WordSize.DWORD, 0L)
        );
    }

    @ParameterizedTest
    @MethodSource("truncationSource")
    void retainsLowBitsAndInterpretsSign(long input, WordSize size, long expected) {
        assertEquals(expected, new NumberImpl(input).trim(size).longValue());
    }

    static Stream<Arguments> bitRepresentationSource() {
        return Stream.of(
            Arguments.of(3L,"0000000000000000000000000000000000000000000000000000000000000011"),
            Arguments.of(-5L,"1111111111111111111111111111111111111111111111111111111111111011")
        );
    }

    @ParameterizedTest
    @MethodSource("bitRepresentationSource")
    void bitRepresentation(long l, String expected) {
        assertEquals(expected, new NumberImpl(l).bitRepresentation());
    }
}
