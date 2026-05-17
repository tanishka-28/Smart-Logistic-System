package service;

import model.DeliveryAgent;
import java.util.ArrayList;
import java.util.List;

public class AgentPool {

    private final List<DeliveryAgent> agents = new ArrayList<>();

    public AgentPool() {
        agents.add(new DeliveryAgent("A1", "Rahul Sharma"));
        agents.add(new DeliveryAgent("A2", "Priya Mehta"));
        agents.add(new DeliveryAgent("A3", "Amit Verma"));
        agents.add(new DeliveryAgent("A4", "Sneha Patil"));
    }

    public DeliveryAgent assignAgent() {
        for (DeliveryAgent agent : agents) {
            if (agent.isAvailable()) {
                agent.setAvailable(false);
                return agent;
            }
        }
        return null;
    }

    public void printAllAgents() {
        System.out.println("\n  === Delivery Agent Status ===");
        for (DeliveryAgent a : agents) {
            a.printProfile();
        }
    }

    public List<DeliveryAgent> getAgents() { return agents; }
}