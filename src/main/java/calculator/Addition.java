package calculator;

public final class Addition implements BinaryOperation {
    @Override
    public Number calculate(WordSize wordSize, Number lhs, Number rhs) {
        return new NumberImpl(lhs.longValue() + rhs.longValue()).trim(wordSize);
    }
}