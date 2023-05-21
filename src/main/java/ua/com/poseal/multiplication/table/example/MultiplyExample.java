package ua.com.poseal.multiplication.table.example;

import static ua.com.poseal.multiplication.table.util.AppConstant.EQUALS;
import static ua.com.poseal.multiplication.table.util.AppConstant.MULTIPLY;

public class MultiplyExample extends Example {
    public MultiplyExample(String first, String second, String result) {
        super(first, second, result);
    }

    @Override
    public String toString() {
        return first + MULTIPLY + second + EQUALS + result;
    }
}
