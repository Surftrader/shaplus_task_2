package ua.com.poseal.multiplication.table.factory;

import ua.com.poseal.multiplication.table.table.BigIntegerTable;
import ua.com.poseal.multiplication.table.table.Table;

import java.math.BigInteger;

public class BigIntegerTableFactory implements TableFactory {

    @Override
    public Table<BigInteger> createTable() {
        return new BigIntegerTable();
    }
}
