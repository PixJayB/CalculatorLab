package calculator;

public interface Operation {
    /**
     * @return trimmed result of operation
     */
    public Number calculate(WordSize wordSize, Number lhs, Number rhs);
}
