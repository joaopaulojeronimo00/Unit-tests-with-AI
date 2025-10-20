package com.example.calc;

public class Operation {
    private final double a;
    private final double b;
    private final Operator operator;

    public enum Operator { ADD, SUBTRACT, MULTIPLY, DIVIDE }

    public Operation(double a, double b, Operator operator) {
        this.a = a;
        this.b = b;
        this.operator = operator;
    }

    public double getA() { return a; }
    public double getB() { return b; }
    public Operator getOperator() { return operator; }
}
