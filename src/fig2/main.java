

// Interfaces for different functionalities
interface Engine {
    void move();
}

interface Driver {
    void navigate();
}

// Engine implementations
class CombustionEngine implements Engine {
    @Override
    public void move() {
        System.out.println("Combustion engine roaring to life!");
    }
}

class ElectricEngine implements Engine {
    @Override
    public void move() {
        System.out.println("Electric engine humming silently!");
    }
}

// Driver implementations
class Human implements Driver {
    private String name;
    
    public Human(String name) {
        this.name = name;
    }
    
    @Override
    public void navigate() {
        System.out.println(name + " is driving manually");
    }
}

class Robot implements Driver {
    @Override
    public void navigate() {
        System.out.println("AI Robot is autonomously navigating");
    }
}

// Transport class using composition
class Transport {
    private Engine engine;
    private Driver driver;
    
    public Transport(Engine engine, Driver driver) {
        this.engine = engine;
        this.driver = driver;
    }
    
    public void deliver(String destination, String cargo) {
        System.out.println("Starting delivery to: " + destination);
        engine.move();
        driver.navigate();
        System.out.println("Delivering: " + cargo + " to " + destination);
        System.out.println("Delivery completed successfully!\n");
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Figure 2: Composition with Interfaces ===");
        
        // Different combinations using composition
        Transport truck = new Transport(new CombustionEngine(), new Human("John"));
        truck.deliver("New York", "Furniture");
        
        Transport tesla = new Transport(new ElectricEngine(), new Robot());
        tesla.deliver("California", "Electronics");
        
        Transport hybrid = new Transport(new ElectricEngine(), new Human("Sarah"));
        hybrid.deliver("Texas", "Groceries");
    }
}