package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.ShortTable;
import ua.com.poseal.multiplication.table.table.Table;

public class ShortTableFactory implements TableFactory{

    @Override
    public Table<Short> createTable() {
        return new ShortTable();
    }
}
