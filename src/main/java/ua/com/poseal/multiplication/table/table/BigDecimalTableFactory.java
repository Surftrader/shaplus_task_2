package ua.com.poseal.multiplication.table.table;

import java.math.BigDecimal;

public class BigDecimalTableFactory implements TableFactory {

    @Override
    public Table<BigDecimal> createTable() {
       return new BigDecimalTable();
    }
}
