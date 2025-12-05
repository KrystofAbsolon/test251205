package printers;

public class Main {

    public static void main(String[] args) {
        Printer[] printers = {new LaserPrinter(),
                new InkjetPrinter(),
                new VirtualPDFPrinter()
        };

        for (Printer p : printers) {
            p.print("Hello world");
            System.out.println(p.getCostPerPage());
        }
        
    }
    
}
