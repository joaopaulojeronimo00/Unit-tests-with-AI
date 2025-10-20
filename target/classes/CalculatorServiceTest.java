// Java
package com.example.calc;

import org.junit.Test;
import static org.junit.Assert.*;

public class CalculatorServiceTest {

    private final CalculatorService calculator = new CalculatorService();
    private static final double DELTA = 1e-9;

    @Test
    public void testAdd() {
        Operation op = new Operation(2.5, 1.5, Operator.ADD);
        double result = calculator.calculate(op);
        assertEquals(4.0, result, DELTA);
    }

    @Test
    public void testSubtract() {
        Operation op = new Operation(5.0, 3.2, Operator.SUBTRACT);
        double result = calculator.calculate(op);
        assertEquals(1.8, result, DELTA);
    }

    @Test
    public void testMultiply() {
        Operation op = new Operation(2.0, 4.5, Operator.MULTIPLY);
        double result = calculator.calculate(op);
        assertEquals(9.0, result, DELTA);
    }

    @Test
    public void testDivide() {
        Operation op = new Operation(9.0, 3.0, Operator.DIVIDE);
        double result = calculator.calculate(op);
        assertEquals(3.0, result, DELTA);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZeroThrows() {
        Operation op = new Operation(1.0, 0.0, Operator.DIVIDE);
        calculator.calculate(op);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullOperationThrows() {
        calculator.calculate(null);
    }
}
