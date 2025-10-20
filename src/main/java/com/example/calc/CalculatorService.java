package com.example.calc;

public class CalculatorService {

    public double calculate(Operation op) {
        if (op == null) throw new IllegalArgumentException("operation must not be null");

        switch (op.getOperator()) {
            case ADD:
                return op.getA() + op.getB();
            case SUBTRACT:
                return op.getA() - op.getB();
            case MULTIPLY:
                return op.getA() * op.getB();
            case DIVIDE:
                if (op.getB() == 0.0) throw new IllegalArgumentException("division by zero");
                return op.getA() / op.getB();
            default:
                throw new IllegalArgumentException("unsupported operator");
        }
    }
}
