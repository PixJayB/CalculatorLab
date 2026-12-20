package calculator;

/**
 * @implSpec Zważywszy na to, że rozmiar słowa nie jest cechą wpływającą na
 *           zachowanie
 *           liczby przy większości
 * 
 */
public class NumberImpl implements Number{
    private long value;

    public NumberImpl(long value) {
        this.value = value;
    }

    public NumberImpl(long value, WordSize wordSize) {
        this.value = value;
        this.trim(wordSize);
    }

    /**
     * 
     * @return Przechowywana wartosc typu <code>long</code>
     */
    public long longValue() {
        return value;
    }

    /**
     * @param wordSize rozmiar słowa
     * 
     * @implSpec Propaguje odpowiedni bit znaku na bity poza rozmiarem słowa
     * 
     * @return <code>this</code>
     */
    public NumberImpl trim(WordSize wordSize) {
        long mask = wordSize.mask();

        long v = 0;
        if (isNegative(wordSize))
            v = ~mask | value;
        else
            v = mask & value;
        this.value = v;
        return this;
    }

    public boolean isNegative(WordSize wordSize) {
        return (value >> (wordSize.value - 1) & 1L) == 1L;
    }

    /**
     * 
     * @param v
     * @return 64-znakowy napis zawierający reprezentację bitową przechowywanej wartości
     */
    public String bitRepresentation() {
        long v = value;
        int n = 64;
        String s = "";
        for (int i = 0; i < n; i++) {
            long rem = v % 2;
            rem = rem * rem;
            v = v >> 1;
            s = (char) ('0' + rem) + s;
        }
        return s;
    }
}
