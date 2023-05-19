package ua.com.poseal.multiplication.table;

public class ByteConverter implements NumberConverter<Byte> {
    @Override
    public Byte convert(String value) {
        return Byte.parseByte(value);
    }
}
