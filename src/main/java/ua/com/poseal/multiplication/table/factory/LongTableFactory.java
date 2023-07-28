package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.LongTable;
import ua.com.poseal.multiplication.table.table.Table;

public class LongTableFactory implements TableFactory{

    @Override
    public Table<Long> createTable() {
        return new LongTable();
    }
}
