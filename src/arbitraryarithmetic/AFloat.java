package arbitraryarithmetic;

public class AFloat {

    public AFloat() {}

    public AFloat(String s) {}

    public AFloat(AFloat other) {}

    public static AFloat parse(String s) {
        return new AFloat(s);
    }
}
