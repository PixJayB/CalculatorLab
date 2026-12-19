import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import calculator.WordSize;

public class WordSizeTest {

    private static Stream<Arguments> sizesSource() {
        return Stream.of(
            Arguments.of(WordSize.BYTE,(byte)8),
            Arguments.of(WordSize.WORD,(byte)16),
            Arguments.of(WordSize.DWORD,(byte)32),
            Arguments.of(WordSize.QWORD,(byte)64)
        );


    }

    @ParameterizedTest
    @MethodSource("sizesSource")
    public void sizes(WordSize wordSize, byte size) {
        assertEquals(size, wordSize.value());
    }
}

