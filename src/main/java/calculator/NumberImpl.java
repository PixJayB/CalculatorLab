package calculator;

public class NumberImpl implements Number{
    private long value;

    public NumberImpl(long value) {
        this.value = value;
    }

    public NumberImpl(long value, WordSize wordSize) {
        this.value = value;
        this.trim(wordSize);
    }

    public long longValue() {
        return value;
    }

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

    @Override
    public boolean equals(Object other) {
        if (other instanceof Number) if (((Number)other).longValue() == this.longValue()) return true;
        return false;
    }
}
