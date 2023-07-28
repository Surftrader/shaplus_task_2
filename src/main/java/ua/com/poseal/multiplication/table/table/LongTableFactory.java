package ua.com.poseal.multiplication.table.table;

public class LongTableFactory implements TableFactory{

    @Override
    public Table<Long> createTable() {
        return new LongTable();
    }
}
