package model;

// INHERITANCE + POLYMORPHISM
public class ExpressShipment extends Shipment {

    public ExpressShipment() {
        super("Express");
    }

    @Override
    public double calculateCost() {
        return weight * 10 + distance * 3;
    }

    @Override
    public int estimatedDays() {
        return 2;
    }
}