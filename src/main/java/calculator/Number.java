package calculator;

import java.util.BitSet;

public class Number {
    private BitSet bitSet;

    public Number(long value, WordSize wSize) {
        this.bitSet = BitSet.valueOf(new long[] { value });
    }

    public long getLongValue() {
        long ret = bitSet.toLongArray()[0];
        return ret;
    }

    public String represent(NumericSystem nsystem) {
        return nsystem.represent(this.getLongValue());
    }
}