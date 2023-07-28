package ua.com.poseal.multiplication.table.table;

public class ShortTableFactory implements TableFactory{

    @Override
    public Table<Short> createTable() {
        return new ShortTable();
    }
}
