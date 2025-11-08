package ict22;

public class SumClass {

    public static double calculateSum() {
        double sum = 0.0;
        double i = 1.0;
        do {
            sum += i;
            i -= 0.1;
        } while (i >= 0.1);
        return Math.round(sum * 100.0) / 100.0;
    }
}


