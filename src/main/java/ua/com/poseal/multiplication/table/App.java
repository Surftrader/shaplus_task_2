package ua.com.poseal.multiplication.table;

import ua.com.poseal.multiplication.table.calculator.Calculator;
import ua.com.poseal.multiplication.table.calculator.CalculatorCreator;
import ua.com.poseal.multiplication.table.example.Example;
import ua.com.poseal.multiplication.table.example.MultiplyExample;
import ua.com.poseal.multiplication.table.exception.AppException;
import ua.com.poseal.multiplication.table.loader.Loader;
import ua.com.poseal.multiplication.table.util.Validator;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class App {

    public static void main(String[] args) {

        try {
            Loader loader = new Loader();
            Properties systemProperties = loader.getSystemProperties();
            Properties properties = loader.getFileProperties();

            String type = systemProperties.getProperty(DATA_TYPE);

            // Validate entered properties
            Validator validator = new Validator();
            validator.validateProperties(properties, type);

            // Get calculator
            Calculator calculator = new CalculatorCreator().createCalculator(type);

            // Is type BigInteger or BigDecimal
            boolean isBigTypeValue = type.equalsIgnoreCase(BIG_INTEGER) || type.equalsIgnoreCase(BIG_DECIMAL);

            // Fill Example list
            List<Example> examples = fillExampleList(properties, calculator, validator, isBigTypeValue);

            // Print result
            printResult(examples);

        } catch (AppException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void printResult(List<Example> examples) {
        for (Example example : examples) {
            System.out.println(example);
        }
    }

    private static List<Example> fillExampleList(Properties properties,
                                                 Calculator calculator,
                                                 Validator validator,
                                                 boolean isBigTypeValue) {
        List<Example> examples = new ArrayList<>();
        String min = properties.getProperty(MIN);
        String max = properties.getProperty(MAX);
        String increment = properties.getProperty(INCREMENT);

        for (BigDecimal i = new BigDecimal(min);
             i.compareTo(new BigDecimal(max)) < 0;
             i = i.add(new BigDecimal(increment))) {
            for (BigDecimal j = new BigDecimal(min);
                 j.compareTo(new BigDecimal(max)) < 0;
                 j = j.add(new BigDecimal(increment))) {

                examples.add(new MultiplyExample(
                        String.valueOf(i),
                        String.valueOf(j),
                        calculator.multiply(String.valueOf(i), String.valueOf(j))));

                if (isBigTypeValue) {
                    if (!validator.isFreeMemoryLeft()) {
                        break;
                    }
                }
            }
        }
        return examples;
    }
}
