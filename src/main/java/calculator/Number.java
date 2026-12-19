package calculator;

public class Number {
    private final long value;
    private final WordSize wordSize;

    public Number(long value, WordSize wSize) {
        this.wordSize = wSize;
        int shift = 64 - wSize.value();
        this.value = (value << shift) >> shift;
    }

    public long getLongValue() {
        return value;
    }

    public String represent(NumericSystem nsystem) {
        return nsystem.represent(value, wordSize);
    }
}
