package ict22;

public class DivisorMultipleClass {

    public static int gcd(int a, int b) {
        int tempA = a;
        int tempB = b;
        do {
            int temp = tempB;
            tempB = tempA % tempB;
            tempA = temp;
        } while (tempB != 0);
        return tempA;
    }

    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
