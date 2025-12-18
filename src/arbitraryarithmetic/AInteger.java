package arbitraryarithmetic;

public class AInteger {

    public AInteger() {}

    public AInteger(String s) {}

    public AInteger(AInteger other) {}

    public static AInteger parse(String s) {
        return new AInteger(s);
    }
}
