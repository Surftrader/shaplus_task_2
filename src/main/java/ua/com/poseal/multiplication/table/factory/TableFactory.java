package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.Table;

public interface TableFactory {
    String BYTE = "byte";
    String SHORT = "short";
    String INT = "int";
    String LONG = "long";
    String FLOAT = "float";
    String DOUBLE = "double";
    String BIG_INTEGER = "bigInteger";
    String BIG_DECIMAL = "bigDecimal";

    Table<?> createTable();
    static TableFactory createTableByType(String type) {
        if (type == null) type = INT;
        switch (type) {
            case BYTE:
                return new ByteTableFactory();
            case SHORT:
                return new ShortTableFactory();
            case LONG:
                return new LongTableFactory();
            case FLOAT:
                return new FloatTableFactory();
            case DOUBLE:
                return new DoubleTableFactory();
            case BIG_INTEGER:
                return new BigIntegerTableFactory();
            case BIG_DECIMAL:
                return new BigDecimalTableFactory();
            default:
                return new IntegerTableFactory();
        }
    }
}
