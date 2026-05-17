package main;

import model.*;
import service.*;

import java.util.Scanner;

// MAIN RUNNER — Member 4
// Ties all 4 modules together into one console application
public class Main {

    public static void main(String[] args) {

        // Initialize shared resources
        AgentPool agentPool         = new AgentPool();
        DeliveryService delivery    = new DeliveryService(agentPool);
        TrackingService tracking    = new TrackingService(delivery);

        Scanner sc = new Scanner(System.in);

        printBanner();

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("  Enter choice: ");
            String choice = sc.nextLine().trim();

            switch (choice) {

                // ── CREATE ORDER ──────────────────────────────────
                case "1":
                    System.out.print("  Weight (kg)      : ");
                    double weight = Double.parseDouble(sc.nextLine().trim());

                    System.out.print("  Distance (km)    : ");
                    double distance = Double.parseDouble(sc.nextLine().trim());

                    System.out.println("  Delivery Type    : ");
                    System.out.println("    1) Standard  (5 days)");
                    System.out.println("    2) Express   (2 days)");
                    System.out.println("    3) Priority  (1 day)");
                    System.out.print("  Choose type      : ");
                    String typeInput = sc.nextLine().trim();

                    String type;
                    switch (typeInput) {
                        case "2": type = "express";  break;
                        case "3": type = "priority"; break;
                        default:  type = "standard"; break;
                    }

                    delivery.createOrder(weight, distance, type);
                    break;

                // ── TRACK ORDER ───────────────────────────────────
                case "2":
                    System.out.print("  Enter Order ID   : ");
                    String orderId = sc.nextLine().trim();
                    tracking.trackOrder(orderId);
                    break;

                // ── VIEW ALL ORDERS ───────────────────────────────
                case "3":
                    tracking.printAllOrders();
                    break;

                // ── VIEW AGENT STATUS ─────────────────────────────
                case "4":
                    agentPool.printAllAgents();
                    break;

                // ── PLACE MULTIPLE ORDERS (shows multithreading) ──
                case "5":
                    System.out.println("\n  [DEMO] Placing 3 simultaneous orders...\n");
                    delivery.createOrder(5, 100, "standard");
                    delivery.createOrder(2, 50,  "express");
                    delivery.createOrder(8, 200, "priority");
                    System.out.println("\n  [INFO] All 3 delivery threads are now running in parallel.");
                    System.out.println("         Watch the status updates appear automatically!\n");
                    break;

                // ── EXIT ──────────────────────────────────────────
                case "0":
                    running = false;
                    System.out.println("\n  Thank you for using Smart Logistics System. Goodbye!\n");
                    break;

                default:
                    System.out.println("  Invalid choice. Please try again.");
            }

            if (running) {
                System.out.println("\n  Press ENTER to continue...");
                sc.nextLine();
            }
        }

        sc.close();
    }

    private static void printBanner() {
        System.out.println("\n  ╔══════════════════════════════════════╗");
        System.out.println("  ║    SMART LOGISTICS SYSTEM  v1.0      ║");
        System.out.println("  ║    PPL Mini Project — Java OOP        ║");
        System.out.println("  ╚══════════════════════════════════════╝\n");
    }

    private static void printMenu() {
        System.out.println("  ─────────────── MENU ───────────────");
        System.out.println("  1. Create New Order");
        System.out.println("  2. Track an Order");
        System.out.println("  3. View All Orders");
        System.out.println("  4. View Delivery Agent Status");
        System.out.println("  5. Demo: Place 3 Orders Simultaneously (Multithreading)");
        System.out.println("  0. Exit");
        System.out.println("  ─────────────────────────────────────");
    }
}