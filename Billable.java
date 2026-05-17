package model;

// INTERFACE: Defines contract for any billable entity
public interface Billable {

    double getBillAmount();

    void printInvoice();
}