package ua.com.poseal.multiplication.table.table;

import ua.com.poseal.multiplication.table.calculator.Calculator;
import ua.com.poseal.multiplication.table.example.Example;
import ua.com.poseal.multiplication.table.example.MultiplyExample;
import ua.com.poseal.multiplication.table.exception.AppException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class MultiplyTable implements Table {
    private final String min;
    private final String max;
    private final String increment;
    private final Calculator calculator;
    private final List<Example> examples;

    public MultiplyTable(String min, String max, String increment, Calculator calculator) {
        this.min = min;
        this.max = max;
        this.increment = increment;
        this.calculator = calculator;
        this.examples = fillExampleList();
    }

    @Override
    public void printResult() {
        for (Example example : examples) {
            System.out.println(example);
        }
    }

    private List<Example> fillExampleList() {
        List<Example> examples = new ArrayList<>();
        for (BigDecimal i = new BigDecimal(min);
             i.compareTo(new BigDecimal(max)) < 0;
             i = i.add(new BigDecimal(increment))) {
            for (BigDecimal j = new BigDecimal(min);
                 j.compareTo(new BigDecimal(max)) < 0;
                 j = j.add(new BigDecimal(increment))) {

                try {
                    createExample(examples, i, j);
                } catch (AppException e) {
                    break;
                }
            }
        }
        return examples;
    }
    private void createExample(List<Example> examples, BigDecimal i, BigDecimal j) {
        try {
            examples.add(new MultiplyExample(
                    String.valueOf(i),
                    String.valueOf(j),
                    calculator.multiply(String.valueOf(i), String.valueOf(j))));
        } catch (AppException e) {
            throw new AppException(e.getMessage());
        }
    }
}
