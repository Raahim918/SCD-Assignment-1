

import java.util.Date;

// Shipping strategy interface
interface Shipping {
    double getCost(Order order);
    Date getDate(Order order);
}

// Concrete shipping strategies
class GroundShipping implements Shipping {
    @Override
    public double getCost(Order order) {
        // Free ground delivery on big orders
        if (order.getTotal() > 100) return 0;
        // $1.5 per kilogram, but $10 minimum
        return Math.max(10, order.getWeight() * 1.5);
    }
    
    @Override
    public Date getDate(Order order) {
        // Ground shipping takes 5-7 days
        return new Date(System.currentTimeMillis() + 6 * 24 * 60 * 60 * 1000);
    }
}

class AirShipping implements Shipping {
    @Override
    public double getCost(Order order) {
        // Air shipping is $5 per kilogram, $25 minimum
        return Math.max(25, order.getWeight() * 5.0);
    }
    
    @Override
    public Date getDate(Order order) {
        // Air shipping takes 1-2 days
        return new Date(System.currentTimeMillis() + 2 * 24 * 60 * 60 * 1000);
    }
}

class ExpressShipping implements Shipping {
    @Override
    public double getCost(Order order) {
        // Express shipping is expensive but fast
        return Math.max(50, order.getWeight() * 8.0);
    }
    
    @Override
    public Date getDate(Order order) {
        // Express shipping next day
        return new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000);
    }
}

// Order class
class Order {
    private double total;
    private double weight;
    private Shipping shipping;
    
    public Order(double total, double weight) {
        this.total = total;
        this.weight = weight;
        this.shipping = new GroundShipping(); // default shipping
    }
    
    public double getTotal() { return total; }
    public double getWeight() { return weight; }
    
    public void setShippingType(Shipping shipping) {
        this.shipping = shipping;
    }
    
    public double getShippingCost() {
        return shipping.getCost(this);
    }
    
    public Date getShippingDate() {
        return shipping.getDate(this);
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Figure 4: Strategy Pattern for Shipping ===");
        
        // Create orders with different weights and totals
        Order smallOrder = new Order(50.0, 2.0);
        Order largeOrder = new Order(150.0, 5.0);
        Order heavyOrder = new Order(75.0, 15.0);
        
        // Test different shipping strategies
        System.out.println("\n--- Small Order (Ground Shipping) ---");
        System.out.printf("Shipping Cost: $%.2f%n", smallOrder.getShippingCost());
        System.out.println("Estimated Delivery: " + smallOrder.getShippingDate());
        
        System.out.println("\n--- Large Order (Free Ground Shipping) ---");
        System.out.printf("Shipping Cost: $%.2f%n", largeOrder.getShippingCost());
        System.out.println("Estimated Delivery: " + largeOrder.getShippingDate());
        
        System.out.println("\n--- Heavy Order (Air Shipping) ---");
        largeOrder.setShippingType(new AirShipping());
        System.out.printf("Shipping Cost: $%.2f%n", largeOrder.getShippingCost());
        System.out.println("Estimated Delivery: " + largeOrder.getShippingDate());
        
        System.out.println("\n--- Small Order (Express Shipping) ---");
        smallOrder.setShippingType(new ExpressShipping());
        System.out.printf("Shipping Cost: $%.2f%n", smallOrder.getShippingCost());
        System.out.println("Estimated Delivery: " + smallOrder.getShippingDate());
    }
}