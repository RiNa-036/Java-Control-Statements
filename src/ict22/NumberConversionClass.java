package ict22;

public class NumberConversionClass {

    public static String decimalToBinary(int decimal) {
        String binary = "";
        int num = decimal;
        do {
            binary = (num % 2) + binary;
            num /= 2;
        } while (num > 0);
        return binary;
    }

    public static String decimalToOctal(int decimal) {
        String octal = "";
        int num = decimal;
        do {
            octal = (num % 8) + octal;
            num /= 8;
        } while (num > 0);
        return octal;
    }

    public static String decimalToHex(int decimal) {
        String hex = "";
        int num = decimal;
        char[] hexChars = "0123456789ABCDEF".toCharArray();
        do {
            hex = hexChars[num % 16] + hex;
            num /= 16;
        } while (num > 0);
        return hex;
    }
}

