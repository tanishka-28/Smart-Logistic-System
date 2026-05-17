package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class DeliveryService {

    private final AgentPool agentPool;
    private final List<Order> orders = new ArrayList<>();

    public DeliveryService(AgentPool agentPool) {
        this.agentPool = agentPool;
    }

    public Order createOrder(double weight, double distance, String type) {

        Shipment shipment;
        switch (type.toLowerCase()) {
            case "express":  shipment = new ExpressShipment();  break;
            case "priority": shipment = new PriorityShipment(); break;
            default:         shipment = new StandardShipment(); break;
        }

        shipment.setWeight(weight);
        shipment.setDistance(distance);

        DeliveryAgent agent = agentPool.assignAgent();
        if (agent == null) {
            System.out.println("  [ERROR] No delivery agents available. Try again later.");
            return null;
        }

        Order order = new Order(shipment, agent);
        orders.add(order);

        System.out.println("\n  [ORDER CREATED]");
        System.out.println("  Order ID : " + order.getOrderId());
        System.out.println("  Agent    : " + agent.getName());
        order.printInvoice();

        // MULTITHREADING: each delivery runs on its own thread
        Thread deliveryThread = new Thread(new DeliveryRunner(order));
        deliveryThread.setName("DeliveryThread-" + order.getOrderId());
        deliveryThread.start();

        return order;
    }

    public Order findOrder(String orderId) {
        for (Order o : orders) {
            if (o.getOrderId().equalsIgnoreCase(orderId)) return o;
        }
        return null;
    }

    public List<Order> getAllOrders() { return orders; }

    // -----------------------------------------------
    // INNER CLASS — implements Runnable (Multithreading)
    // -----------------------------------------------
    private static class DeliveryRunner implements Runnable {

        private final Order order;

        public DeliveryRunner(Order order) {
            this.order = order;
        }

        @Override
        public void run() {
            try {
                String[] stages = {"Packed", "Shipped", "Out for Delivery", "Delivered"};

                for (String stage : stages) {
                    Thread.sleep(2000);
                    order.updateStatus(stage);
                    System.out.println("\n  [" + Thread.currentThread().getName() + "]"
                        + " Order " + order.getOrderId() + " -> " + stage);
                }

                if (order.getAgent() != null) {
                    order.getAgent().completeDelivery();
                    System.out.println("  [AGENT FREE] " + order.getAgent().getName()
                        + " is now available again.");
                }

            } catch (InterruptedException e) {
                System.out.println("  [WARNING] Delivery interrupted: " + order.getOrderId());
                Thread.currentThread().interrupt();
            }
        }
    }
}