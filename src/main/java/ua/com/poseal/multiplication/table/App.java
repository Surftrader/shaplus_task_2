package ua.com.poseal.multiplication.table;

import ua.com.poseal.multiplication.table.calculator.Calculator;
import ua.com.poseal.multiplication.table.calculator.CalculatorCreator;
import ua.com.poseal.multiplication.table.exception.AppException;
import ua.com.poseal.multiplication.table.loader.Loader;
import ua.com.poseal.multiplication.table.table.MultiplyTable;
import ua.com.poseal.multiplication.table.table.Table;
import ua.com.poseal.multiplication.table.util.Validator;

import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class App {

    public static void main(String[] args) {

        try {
            // Get properties from system end file
            Loader loader = new Loader();
            Properties systemProperties = loader.getSystemProperties();
            Properties properties = loader.getFileProperties();

            String type = systemProperties.getProperty(DATA_TYPE) == null ?
                    INT : systemProperties.getProperty(DATA_TYPE);

            // Validate entered properties
            new Validator().validateProperties(properties, type);

            // Get calculator
            Calculator calculator = new CalculatorCreator().createCalculator(type);

            Table table = new MultiplyTable(
                    properties.getProperty(MIN),
                    properties.getProperty(MAX),
                    properties.getProperty(INCREMENT),
                    calculator);

            table.printResult();

        } catch (AppException e) {
            System.out.println(e.getMessage());
        }
    }
}
