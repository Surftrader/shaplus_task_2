package ua.com.poseal.multiplication.table.calculator;

import static ua.com.poseal.multiplication.table.util.AppConstant.DEFAULT_VALUE;

public class ShortCalculator implements Calculator {
    @Override
    public String multiply(String num1, String num2) {
        Short result;
        try {
            int multiply = Short.parseShort(num1) * Short.parseShort(num2);
            result = Short.parseShort(String.valueOf(multiply));
        } catch (NumberFormatException e) {
            return DEFAULT_VALUE;
        }
        return String.valueOf(result);
    }
}
