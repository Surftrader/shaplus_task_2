package ua.com.poseal.multiplication.table;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ua.com.poseal.multiplication.table.exception.AppException;
import ua.com.poseal.multiplication.table.table.Table;
import ua.com.poseal.multiplication.table.table.TableFactory;
import ua.com.poseal.multiplication.table.util.Loader;

import java.util.Optional;
import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.DATA_TYPE;
import static ua.com.poseal.multiplication.table.util.AppConstant.INT;

public class App {
    public static final Logger logger = LoggerFactory.getLogger("LOGGER");
    public static final Logger printer = LoggerFactory.getLogger("PRINT");
    public static final Logger log = LoggerFactory.getLogger("FILE");

    public static void main(String[] args) {
        try {
            App app = new App();
            app.run();
        } catch (AppException e) {
            printer.error(e.getMessage());
        }
    }

    private void run() {
        Properties properties = new Loader().getFileProperties();
        String value = Optional.ofNullable(System.getProperty(DATA_TYPE)).orElse(INT);
        properties.setProperty(DATA_TYPE, value);

        Table<?> table = TableFactory.getTable(properties);
        table.print();
    }
}
