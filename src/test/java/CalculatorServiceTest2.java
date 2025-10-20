// Created by Gemini 2.0 Flash

import org.junit.jupiter.api.Test;

import com.example.calc.CalculatorService;
import com.example.calc.Operation;
import com.example.calc.Operation.Operator;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorServiceTest2 {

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

    @Test
    public void testDivideByZeroThrows() {
        Operation op = new Operation(1.0, 0.0, Operator.DIVIDE);
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(op);
        });
    }

    @Test
    public void testNullOperationThrows() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate(null);
        });
    }

    @Test
    public void testAddNegativeNumbers() {
        Operation op = new Operation(-2.0, -3.0, Operator.ADD);
        double result = calculator.calculate(op);
        assertEquals(-5.0, result, DELTA);
    }

    @Test
    public void testSubtractNegativeNumbers() {
        Operation op = new Operation(5.0, -3.0, Operator.SUBTRACT);
        double result = calculator.calculate(op);
        assertEquals(8.0, result, DELTA);
    }

    @Test
    public void testMultiplyNegativeNumbers() {
        Operation op = new Operation(-2.0, 3.0, Operator.MULTIPLY);
        double result = calculator.calculate(op);
        assertEquals(-6.0, result, DELTA);
    }

     @Test
    public void testMultiplyZero() {
        Operation op = new Operation(10.0, 0.0, Operator.MULTIPLY);
        double result = calculator.calculate(op);
        assertEquals(0.0, result, DELTA);
    }

    @Test
    public void testDivideNegativeNumbers() {
        Operation op = new Operation(-9.0, 3.0, Operator.DIVIDE);
        double result = calculator.calculate(op);
        assertEquals(-3.0, result, DELTA);
    }

    @Test
    public void testDivideWithDecimalResult() {
        Operation op = new Operation(10.0, 4.0, Operator.DIVIDE);
        double result = calculator.calculate(op);
        assertEquals(2.5, result, DELTA);
    }
}