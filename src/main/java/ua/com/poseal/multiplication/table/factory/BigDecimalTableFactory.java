package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.BigDecimalTable;
import ua.com.poseal.multiplication.table.table.Table;

import java.math.BigDecimal;

public class BigDecimalTableFactory implements TableFactory {

    @Override
    public Table<BigDecimal> createTable() {
       return new BigDecimalTable();
    }
}
