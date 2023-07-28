package ua.com.poseal.multiplication.table.table;

public class DoubleTableFactory implements TableFactory {

    @Override
    public Table<Double> createTable() {
        return new DoubleTable();
    }
}
