package ua.com.poseal.multiplication.table.table;

public class ByteTableFactory implements TableFactory {

    @Override
    public Table<Byte> createTable() {
        return new ByteTable();
    }
}
