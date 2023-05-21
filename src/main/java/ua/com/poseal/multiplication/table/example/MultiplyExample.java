package ua.com.poseal.multiplication.table.example;

public class MultiplyExample extends Example {
    public MultiplyExample(String first, String second, String result) {
        super(first, second, result);
    }

    @Override
    public String toString() {
        return first + " * " + second + " = " + result;
    }
}
