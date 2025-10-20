// Created by GTP-5 mini 

import org.junit.jupiter.api.Test;

import com.example.calc.CalculatorService;
import com.example.calc.Operation;
import com.example.calc.Operation.Operator;

import static org.junit.jupiter.api.Assertions.*;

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
}
