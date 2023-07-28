package ua.com.poseal.multiplication.table.table;

public class IntegerTableFactory implements TableFactory {

    @Override
    public Table<Integer> createTable() {
        return new IntegerTable();
    }
}
