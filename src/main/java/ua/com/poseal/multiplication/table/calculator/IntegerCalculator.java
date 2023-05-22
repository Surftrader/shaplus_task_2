package ua.com.poseal.multiplication.table.calculator;

import java.math.BigInteger;

import static ua.com.poseal.multiplication.table.util.AppConstant.DEFAULT_VALUE;

public class IntegerCalculator implements Calculator {
    @Override
    public String multiply(String num1, String num2) {
        Integer result;
        try {
            BigInteger multiply = new BigInteger(num1).multiply(new BigInteger(num2));
            result = Integer.parseInt(String.valueOf(multiply));
        } catch (NumberFormatException e) {
            return DEFAULT_VALUE;
        }
        return String.valueOf(result);
    }
}
