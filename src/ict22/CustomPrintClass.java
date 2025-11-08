package ict22;

public class CustomPrintClass {

    private String message;

    public CustomPrintClass(String message) {
        this.message = message;
    }

    public void pr() {
        int i = 0;
        do {
            System.out.print(message.charAt(i));
            i++;
        } while (i < message.length());
        System.out.println(); // move to next line
    }
}

