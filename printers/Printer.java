package printers;

public abstract class Printer {

    public Printer() {}

    public void print(String text) {
        System.out.println("Printing: " + text);
    }

    public abstract float getCostPerPage();
}