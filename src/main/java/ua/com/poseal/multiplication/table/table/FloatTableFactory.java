package ua.com.poseal.multiplication.table.table;

public class FloatTableFactory implements TableFactory {
    @Override
    public Table<Float> createTable() {
        return new FloatTable();
    }
}
