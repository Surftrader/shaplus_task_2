package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.IntegerTable;
import ua.com.poseal.multiplication.table.table.Table;

public class IntegerTableFactory implements TableFactory {

    @Override
    public Table<Integer> createTable() {
        return new IntegerTable();
    }
}
