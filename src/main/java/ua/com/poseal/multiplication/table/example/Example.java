package ua.com.poseal.multiplication.table.example;

public abstract class Example {
    public final String first;
    public final String second;
    public final String result;

    public Example(String first, String second, String result) {
        this.first = first;
        this.second = second;
        this.result = result;
    }
}
