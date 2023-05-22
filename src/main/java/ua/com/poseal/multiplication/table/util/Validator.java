package ua.com.poseal.multiplication.table.util;

import ua.com.poseal.multiplication.table.exception.AppException;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class Validator {
    public void validate(String property, String type) {
        try {
            if (property == null) {
                throw new AppException("Invalid property value");
            }
            switch (type) {
                case BYTE:
                    Byte.parseByte(property);
                    return;
                case SHORT:
                    Short.parseShort(property);
                    return;
                case LONG:
                    Long.parseLong(property);
                    return;
                case DOUBLE:
                    double d = Double.parseDouble(property);
                    if (Double.isInfinite(d)) {
                        throw new AppException("The number is infinity");
                    }
                    return;
                case FLOAT:
                    float f = Float.parseFloat(property);
                    if (Float.isInfinite(f)) {
                        throw new AppException("The number is infinity");
                    }
                    return;
                case BIG_INTEGER:
                    new BigInteger(property);
                    return;
                case BIG_DECIMAL:
                    new BigDecimal(property);
                    return;
                default:
                    Integer.parseInt(property);
            }
        } catch (NumberFormatException | AppException e) {
            throw new AppException("Invalid property value");
        }
    }

    public void validateProperties(Properties properties, String type) {
        try {

            String min = properties.getProperty(MIN);
            String max = properties.getProperty(MAX);
            String increment = properties.getProperty(INCREMENT);

            validate(min, type);
            validate(max, type);
            validate(increment, type);

            // MIN > MAX
            if (new BigDecimal(min).compareTo(new BigDecimal(max)) > 0) {
                throw new AppException("MAX value must be more than MIN value");
            }
            // INCREMENT <= 0
            if (new BigDecimal(increment).compareTo(new BigDecimal(0)) <= 0) {
                throw new AppException("INCREMENT value must be more than 0");
            }
        } catch (AppException e) {
            throw new AppException(e.getMessage());
        }
    }

    public boolean isNotFreeMemoryLeft() {
        Runtime runtime = Runtime.getRuntime();
        BigDecimal freeMemory = new BigDecimal(runtime.freeMemory());
        return freeMemory.compareTo(new BigDecimal(FREE_MEMORY_LIMIT)) < 0;
    }
}
