package ua.com.poseal.multiplication.table.table;

import ua.com.poseal.multiplication.table.App;
import ua.com.poseal.multiplication.table.exception.AppException;

import java.util.Properties;

public abstract class Table<T extends Number & Comparable<T>> {

    public T min;
    public T max;
    public T increment;

    public Table(Properties properties) {
        initProperties(properties);
        isConsistent();
    }

    protected boolean isConsistent() {
        if (min.compareTo(max) > 0) {
            throw new AppException("Min value must be less than or equal to max value");
        }
        if (isIncrementNegative()) {
            throw new AppException("Min value must be more than 0");
        }
        return true;
    }

    public abstract boolean isIncrementNegative();

    public void print() {
        for (T a = clone(min); a.compareTo(max) <= 0; a = addIncrement(a, increment)) {
            for (T b = clone(min); b.compareTo(max) <= 0; b = addIncrement(b, increment)) {
                App.printer.info("{} * {} = {} ", a, b, multiply(a, b));
            }
            App.printer.info(" ");
        }
    }

    public abstract void initProperties(Properties properties);

    public abstract T multiply(T t1, T t2);

    public abstract T addIncrement(T value, T increment);

    public abstract T clone(T t);

}
