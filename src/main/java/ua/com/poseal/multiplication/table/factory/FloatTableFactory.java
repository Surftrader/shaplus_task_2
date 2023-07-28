package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.FloatTable;
import ua.com.poseal.multiplication.table.table.Table;

public class FloatTableFactory implements TableFactory {
    @Override
    public Table<Float> createTable() {
        return new FloatTable();
    }
}
