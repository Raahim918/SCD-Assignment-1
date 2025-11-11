// Granular interfaces instead of one bloated interface
interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

interface Faxable {

    void fax();
}

// Classes implement only what they need
class BasicPrinter implements Printable {
    private String model;
    
    public BasicPrinter(String model) {
        this.model = model;
    }
    
    @Override
    public void print() {
        System.out.println(model + " is printing document...");
    }
}

class AllInOnePrinter implements Printable, Scannable, Faxable {
    private String model;
    
    public AllInOnePrinter(String model) {
        this.model = model;
    }
    
    @Override
    public void print() {
        System.out.println(model + " is printing high quality document");
    }
    
    @Override
    public void scan() {
        System.out.println(model + " is scanning document to digital format");
    }
    
    @Override
    public void fax() {
        System.out.println(model + " is sending fax to destination");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Figure 1: Interface Segregation ===");
        
        BasicPrinter basic = new BasicPrinter("HP LaserJet");
        basic.print();
        
        AllInOnePrinter advanced = new AllInOnePrinter("Canon MegaTank");
        advanced.print();
        advanced.scan();
        advanced.fax();
    }
}