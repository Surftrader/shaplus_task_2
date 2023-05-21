package ua.com.poseal.multiplication.table;

import ua.com.poseal.multiplication.table.calculator.Calculator;
import ua.com.poseal.multiplication.table.calculator.CalculatorCreator;
import ua.com.poseal.multiplication.table.example.Example;
import ua.com.poseal.multiplication.table.example.MultiplyExample;
import ua.com.poseal.multiplication.table.exception.AppException;
import ua.com.poseal.multiplication.table.util.Validator;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.*;

public class App {

    public static void main(String[] args) {

        try {
            // Get type from system properties
            String type = System.getProperty(DATA_TYPE);
//            String type = "byte";

            // Get properties from file
            Properties properties = downloadProperties();

            // Validate entered properties
            new Validator().validateProperties(properties, type);

            // Fill Example list
            List<Example> examples = fillExampleList(properties, type);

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

    private static List<Example> fillExampleList(Properties properties, String type) {
        List<Example> examples = new ArrayList<>();
        String min = properties.getProperty(MIN);
        String max = properties.getProperty(MAX);
        String increment = properties.getProperty(INCREMENT);

        CalculatorCreator calculatorCreator = new CalculatorCreator();
        Calculator calculator = calculatorCreator.createCalculator(type);

        for (BigDecimal i = new BigDecimal(min);
             i.compareTo(new BigDecimal(max)) < 0;
             i = i.add(new BigDecimal(increment))) {
            for (BigDecimal j = new BigDecimal(min);
                 j.compareTo(new BigDecimal(max)) < 0;
                 j = j.add(new BigDecimal(increment))) {
                examples.add(
                        new MultiplyExample(
                                String.valueOf(i),
                                String.valueOf(j),
                                calculator.multiply(String.valueOf(i), String.valueOf(j))));
            }
        }
        return examples;
    }

    private static Properties downloadProperties() {
        Properties properties = new Properties();
        File file = new File(PROPERTY_FOLDER + File.separator + PROPERTY_FILE);
        if (file.exists()) {
            downloadExternalProperties(properties, file);
        } else {
            downloadInternalProperties(properties);
        }
        return properties;
    }

    private static void downloadExternalProperties(Properties properties, File file) {
        try (InputStream is = new FileInputStream(file)) {
            Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
            properties.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void downloadInternalProperties(Properties properties) {
        try (InputStream is = App.class.getClassLoader().getResourceAsStream(PROPERTY_FILE)) {
            Reader reader = new InputStreamReader(Objects.requireNonNull(is), StandardCharsets.UTF_8);
            properties.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
