package ua.com.poseal.multiplication.table.table;

import java.math.BigInteger;

public class BigIntegerTableFactory implements TableFactory {

    @Override
    public Table<BigInteger> createTable() {
        return new BigIntegerTable();
    }
}
