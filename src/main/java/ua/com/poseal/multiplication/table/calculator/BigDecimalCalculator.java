package ua.com.poseal.multiplication.table.calculator;

import ua.com.poseal.multiplication.table.exception.AppException;
import ua.com.poseal.multiplication.table.util.Validator;

import java.math.BigDecimal;

import static ua.com.poseal.multiplication.table.util.AppConstant.DEFAULT_VALUE;

public class BigDecimalCalculator implements Calculator {
    private final Validator validator;

    public BigDecimalCalculator() {
        this.validator = new Validator();
    }

    @Override
    public String multiply(String num1, String num2) {
        BigDecimal result;
        try {
            result = new BigDecimal(num1).multiply(new BigDecimal(num2));
            if (validator.isNotFreeMemoryLeft()) {
                throw new AppException("Free memory is not left");
            }
        } catch (NumberFormatException | AppException e) {
            return DEFAULT_VALUE;
        }
        return String.valueOf(result);
    }
}
