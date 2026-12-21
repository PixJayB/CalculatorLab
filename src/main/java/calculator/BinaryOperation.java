package calculator;

public interface BinaryOperation {
    /**
     * @return trimmed result of operation
     */
    public Number calculate(WordSize wordSize, Number lhs, Number rhs);
}
