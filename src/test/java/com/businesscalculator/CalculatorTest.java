package com.businesscalculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class CalculatorTest {
    private final Calculator calculator = new Calculator();

    @Test
    void addsAmounts() {
        assertEquals(new BigDecimal("1525.00"), calculator.add(new BigDecimal("1250"), new BigDecimal("275")));
    }

    @Test
    void subtractsAmounts() {
        assertEquals(new BigDecimal("975.00"), calculator.subtract(new BigDecimal("1250"), new BigDecimal("275")));
    }

    @Test
    void multipliesAmounts() {
        assertEquals(new BigDecimal("343750.00"), calculator.multiply(new BigDecimal("1250"), new BigDecimal("275")));
    }

    @Test
    void dividesAmounts() {
        assertEquals(new BigDecimal("50.00"), calculator.divide(new BigDecimal("1250"), new BigDecimal("25")));
    }

    @Test
    void rejectsDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> calculator.divide(new BigDecimal("1250"), BigDecimal.ZERO));
    }
}
