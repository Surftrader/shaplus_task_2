package ua.com.poseal.multiplication.table.calculator;

import java.math.BigDecimal;
import java.math.BigInteger;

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
            case BIG_INTEGER:
                return new BigIntegerCalculator();
            case BIG_DECIMAL:
                return new BigDecimalCalculator();
            default:
                return new IntegerCalculator();
        }
    }
}
