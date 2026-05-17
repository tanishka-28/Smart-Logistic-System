package model;

// ENCAPSULATION: Delivery agent with controlled availability state
public class DeliveryAgent {

    private final String id;
    private final String name;
    private boolean available;
    private int deliveriesCompleted;

    public DeliveryAgent(String id, String name) {
        this.id                  = id;
        this.name                = name;
        this.available           = true;
        this.deliveriesCompleted = 0;
    }

    // Called when a delivery is finished
    public void completeDelivery() {
        this.available = true;
        this.deliveriesCompleted++;
    }

    public void printProfile() {
        System.out.println("  Agent [" + id + "] " + name
            + " | Available: " + available
            + " | Deliveries Done: " + deliveriesCompleted);
    }

    // Getters & Setters
    public String getId()           { return id; }
    public String getName()         { return name; }
    public boolean isAvailable()    { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public int getDeliveriesCompleted()         { return deliveriesCompleted; }
}