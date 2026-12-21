package calculator;

public class SignSwap implements UnaryOperation {
    @Override
    public Number calculate(WordSize wordSize, Number Operand) {
        return new NumberImpl(~Operand.longValue() + 1);
    }
}
