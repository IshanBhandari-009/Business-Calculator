package com.businesscalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Calculator {
    private static final int SCALE = 2;

    public BigDecimal add(BigDecimal left, BigDecimal right) {
        return left.add(right).setScale(SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal subtract(BigDecimal left, BigDecimal right) {
        return left.subtract(right).setScale(SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal multiply(BigDecimal left, BigDecimal right) {
        return left.multiply(right).setScale(SCALE, RoundingMode.HALF_UP);
    }

    public BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        if (divisor.compareTo(BigDecimal.ZERO) == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return dividend.divide(divisor, SCALE, RoundingMode.HALF_UP);
    }
}
