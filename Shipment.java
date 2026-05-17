package model;

// ABSTRACTION: Abstract base class — cannot be instantiated directly
// ENCAPSULATION: All fields are private/protected with getters/setters
public abstract class Shipment {

    protected double weight;
    protected double distance;
    private String shipmentType;

    public Shipment(String shipmentType) {
        this.shipmentType = shipmentType;
    }

    // ABSTRACTION: Subclasses MUST implement their own cost calculation
    public abstract double calculateCost();

    // ABSTRACTION: Subclasses MUST define delivery time estimate
    public abstract int estimatedDays();

    // Display shipment summary
    public void displayInfo() {
        System.out.println("  Type     : " + shipmentType);
        System.out.println("  Weight   : " + weight + " kg");
        System.out.println("  Distance : " + distance + " km");
        System.out.printf("  Cost     : Rs %.2f%n", calculateCost());
        System.out.println("  ETA      : " + estimatedDays() + " day(s)");
    }

    // Getters & Setters
    public double getWeight() { return weight; }
    public void setWeight(double weight) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be positive.");
        this.weight = weight;
    }

    public double getDistance() { return distance; }
    public void setDistance(double distance) {
        if (distance <= 0) throw new IllegalArgumentException("Distance must be positive.");
        this.distance = distance;
    }

    public String getShipmentType() { return shipmentType; }
}