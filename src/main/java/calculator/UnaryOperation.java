package calculator;

public interface UnaryOperation {
    /**
     * @return trimmed result of operation
     */
    public Number calculate(WordSize wordSize, Number operatnd);

}
