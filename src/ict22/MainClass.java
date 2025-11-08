package ict22;

public class MainClass {

    public static void main(String[] args) {

        // 1. SumClass
        System.out.println("Sum of series 1 + 0.9 + ... + 0.1 = " + SumClass.calculateSum());

        // 2. DivisorMultipleClass
        int a = 12, b = 18;
        System.out.println("GCD of " + a + " and " + b + " = " + DivisorMultipleClass.gcd(a, b));
        System.out.println("LCM of " + a + " and " + b + " = " + DivisorMultipleClass.lcm(a, b));

        // 3. NumberConversionClass
        int num = 25;
        System.out.println("Decimal " + num + " to Binary: " + NumberConversionClass.decimalToBinary(num));
        System.out.println("Decimal " + num + " to Octal: " + NumberConversionClass.decimalToOctal(num));
        System.out.println("Decimal " + num + " to Hex: " + NumberConversionClass.decimalToHex(num));

        // 4. CustomPrintClass
        CustomPrintClass cpObj = new CustomPrintClass("Hello from CustomPrintClass!");
        cpObj.pr();
    }
}

