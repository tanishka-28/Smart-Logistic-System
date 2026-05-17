package model;

// INHERITANCE + POLYMORPHISM
public class PriorityShipment extends Shipment {

    public PriorityShipment() {
        super("Priority");
    }

    @Override
    public double calculateCost() {
        return weight * 15 + distance * 5;
    }

    @Override
    public int estimatedDays() {
        return 1;
    }
}