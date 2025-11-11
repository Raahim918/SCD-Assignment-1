

// Employee interface and implementations
interface Employee {
    void doWork();
}

class Programmer implements Employee {
    @Override
    public void doWork() {
        System.out.println("Programmer is writing code...");
    }
}

class Designer implements Employee {
    @Override
    public void doWork() {
        System.out.println("Designer is creating UI designs...");
    }
}

class Tester implements Employee {
    @Override
    public void doWork() {
        System.out.println("Tester is testing software...");
    }
}

// Abstract Company class
abstract class Company {
    public void createSoftware() {
        System.out.println("\n=== Starting Software Development ===");
        Employee employee1 = getEmployee();
        Employee employee2 = getEmployee();
        
        employee1.doWork();
        employee2.doWork();
        System.out.println("Software development completed!");
    }
    
    // Factory method - to be implemented by subclasses
    public abstract Employee getEmployee();
}

// Concrete company implementations
class GameDevCompany extends Company {
    @Override
    public Employee getEmployee() {
        // Game companies need designers and programmers
        return Math.random() > 0.5 ? new Designer() : new Programmer();
    }
}

class OutsourcingCompany extends Company {
    @Override
    public Employee getEmployee() {
        // Outsourcing companies provide various specialists
        double random = Math.random();
        if (random < 0.33) return new Programmer();
        else if (random < 0.66) return new Designer();
        else return new Tester();
    }
}

class SoftwareHouse extends Company {
    @Override
    public Employee getEmployee() {
        // Software houses focus on programming
        return new Programmer();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Figure 3: Factory Method Pattern ===");
        
        Company gameCompany = new GameDevCompany();
        gameCompany.createSoftware();
        
        Company outsourcing = new OutsourcingCompany();
        outsourcing.createSoftware();
        
        Company softwareHouse = new SoftwareHouse();
        softwareHouse.createSoftware();
    }
}