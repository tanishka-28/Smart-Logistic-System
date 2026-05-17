package model;

// INHERITANCE: StandardShipment extends Shipment
// POLYMORPHISM: Overrides calculateCost() and estimatedDays()
public class StandardShipment extends Shipment {

    public StandardShipment() {
        super("Standard");
    }

    @Override
    public double calculateCost() {
        return weight * 5 + distance * 2;
    }

    @Override
    public int estimatedDays() {
        return 5;
    }
}