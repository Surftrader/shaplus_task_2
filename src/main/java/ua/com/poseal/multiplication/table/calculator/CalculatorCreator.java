package ua.com.poseal.multiplication.table.calculator;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class CalculatorCreator {
    public Calculator createCalculator(String type) {
        if (type == null) type = INT;
        switch (type) {
            case BYTE:
                return new ByteCalculator();
            case SHORT:
                return new ShortCalculator();
            case LONG:
                return new LongCalculator();
            case DOUBLE:
                return new DoubleCalculator();
            case FLOAT:
                return new FloatCalculator();
            default:
                return new IntegerCalculator();
        }
    }
}
