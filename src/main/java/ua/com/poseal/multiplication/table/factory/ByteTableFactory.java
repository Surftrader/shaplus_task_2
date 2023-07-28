package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.ByteTable;
import ua.com.poseal.multiplication.table.table.Table;

public class ByteTableFactory implements TableFactory {

    @Override
    public Table<Byte> createTable() {
        return new ByteTable();
    }
}
