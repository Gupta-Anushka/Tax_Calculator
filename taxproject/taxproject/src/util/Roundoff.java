package util;

public class Roundoff {
    public static double roundVal(double value) {
        return Math.ceil(value * 20.0) / 20.0;
    }
}
