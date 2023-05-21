package ua.com.poseal.multiplication.table.calculator;

import java.math.BigDecimal;

import static ua.com.poseal.multiplication.table.util.AppConstant.DEFAULT_VALUE;

public class ShortCalculator implements Calculator {
    @Override
    public String multiply(String num1, String num2) {
        String result;
        try {
            BigDecimal multiply = new BigDecimal(num1).multiply(new BigDecimal(num2));
            result = String.valueOf(Short.parseShort(String.valueOf(multiply)));
        } catch (NumberFormatException e) {
            return DEFAULT_VALUE;
        }
        return result;
    }
}
