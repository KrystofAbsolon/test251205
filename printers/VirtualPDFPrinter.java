package printers;

public class VirtualPDFPrinter extends Printer {

    public VirtualPDFPrinter() {}

    @Override
    public void print(String text) {
        System.out.println("Printing PDF: " + text);
    }

    @Override
    public float getCostPerPage() {
        return 0;
    }

    
    
}
