package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.DoubleTable;
import ua.com.poseal.multiplication.table.table.Table;

public class DoubleTableFactory implements TableFactory {

    @Override
    public Table<Double> createTable() {
        return new DoubleTable();
    }
}
