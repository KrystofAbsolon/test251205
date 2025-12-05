package printers;

public class LaserPrinter extends Printer {
    private float cartridgeCost = 150f;
    private int canPrintPages = 2500;

    public LaserPrinter() {}

    @Override
    public void print(String text) {
        System.out.println("Laser printing: " + text);
    }

    @Override
    public float getCostPerPage() {
        return cartridgeCost/(float)canPrintPages;
    }
    
}
