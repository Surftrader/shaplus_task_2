package ua.com.poseal.multiplication.table.calculator;

import static ua.com.poseal.multiplication.table.util.AppConstant.DEFAULT_VALUE;

public class ByteCalculator implements Calculator {
    @Override
    public String multiply(String num1, String num2) {
        byte result;
        try {
            int multiply = Byte.parseByte(num1) * Byte.parseByte(num2);
            result = Byte.parseByte(String.valueOf(multiply));
        } catch (NumberFormatException e) {
            return DEFAULT_VALUE;
        }
        return String.valueOf(result);
    }
}
