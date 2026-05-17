package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

// ENCAPSULATION: All fields private with controlled access
// INTERFACE IMPLEMENTATION: Implements both Trackable and Billable
public class Order implements Trackable, Billable {

    private static int counter = 100;

    private final String orderId;
    private final Shipment shipment;
    private DeliveryAgent agent;
    private String status;
    private final String createdAt;

    // Tracking history — all status changes are logged
    private final List<String> trackingHistory = new ArrayList<>();

    public Order(Shipment shipment, DeliveryAgent agent) {
        this.orderId    = "ORD" + (++counter);
        this.shipment   = shipment;
        this.agent      = agent;
        this.status     = "Placed";
        this.createdAt  = LocalDateTime.now()
                           .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        trackingHistory.add("[" + createdAt + "] Order Placed");
    }

    // --- Trackable Interface Methods ---

    @Override
    public String getStatus() {
        return status;
    }

    @Override
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        String timestamp = LocalDateTime.now()
                            .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        trackingHistory.add("[" + timestamp + "] Status updated to: " + newStatus);
    }

    @Override
    public void printTrackingHistory() {
        System.out.println("\n  === Tracking History for " + orderId + " ===");
        for (String entry : trackingHistory) {
            System.out.println("  " + entry);
        }
    }

    // --- Billable Interface Methods ---

    @Override
    public double getBillAmount() {
        return shipment.calculateCost();
    }

    @Override
    public void printInvoice() {
        System.out.println("\n  ============= INVOICE =============");
        System.out.println("  Order ID  : " + orderId);
        System.out.println("  Agent     : " + (agent != null ? agent.getName() : "N/A"));
        System.out.println("  Created   : " + createdAt);
        shipment.displayInfo();
        System.out.printf("  TOTAL DUE : Rs %.2f%n", getBillAmount());
        System.out.println("  ====================================");
    }

    // --- Getters ---
    public String getOrderId()    { return orderId; }
    public Shipment getShipment() { return shipment; }
    public DeliveryAgent getAgent() { return agent; }
}