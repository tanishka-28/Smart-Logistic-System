package service;

import model.Order;

public class TrackingService {

    private final DeliveryService deliveryService;

    public TrackingService(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    public void trackOrder(String orderId) {
        Order order = deliveryService.findOrder(orderId);

        if (order == null) {
            System.out.println("  [ERROR] Order not found: " + orderId);
            return;
        }

        System.out.println("\n  === Live Tracking: " + orderId + " ===");
        System.out.println("  Current Status : " + order.getStatus());

        order.printTrackingHistory();
        printProgressBar(order.getStatus());
    }

    public void printAllOrders() {
        java.util.List<Order> orders = deliveryService.getAllOrders();
        if (orders.isEmpty()) {
            System.out.println("  No orders in the system yet.");
            return;
        }
        System.out.println("\n  === All Orders ===");
        for (Order o : orders) {
            System.out.println("  " + o.getOrderId()
                + " | " + o.getShipment().getShipmentType()
                + " | Rs " + String.format("%.2f", o.getBillAmount())
                + " | " + o.getStatus()
                + " | Agent: " + o.getAgent().getName());
        }
    }

    private void printProgressBar(String status) {
        String[] stages = {"Placed", "Packed", "Shipped", "Out for Delivery", "Delivered"};
        int current = 0;
        for (int i = 0; i < stages.length; i++) {
            if (stages[i].equalsIgnoreCase(status)) { current = i; break; }
        }
        System.out.print("\n  Progress: [");
        for (int i = 0; i < stages.length; i++) {
            System.out.print(i <= current ? "##" : "--");
        }
        System.out.println("] " + stages[current]);
    }
}