package printers;

public class InkjetPrinter extends Printer {
    private float cartridgeCost = 40f;
    private int canPrintPages = 200;

    public InkjetPrinter() {}

    @Override
    public void print(String text) {
        System.out.println("Inkjet printing: " + text);
    }

    @Override
    public float getCostPerPage() {
        return cartridgeCost/(float)canPrintPages;
    }
    
}
