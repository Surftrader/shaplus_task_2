package ua.com.poseal.multiplication.table.table;

import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class TableFactory {
    public static Table<?> getTable(Properties properties) {
        String type = properties.getProperty(DATA_TYPE);
        if (type == null) type = INT;
        switch (type) {
            case BYTE:
                return new ByteTable(properties);
            case SHORT:
                return new ShortTable(properties);
            case LONG:
                return new LongTable(properties);
            case FLOAT:
                return new FloatTable(properties);
            case DOUBLE:
                return new DoubleTable(properties);
            case BIG_INTEGER:
                return new BigIntegerTable(properties);
            case BIG_DECIMAL:
                return new BigDecimalTable(properties);
            default:
                return new IntegerTable(properties);
        }
    }
}
