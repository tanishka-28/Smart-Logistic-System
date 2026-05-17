package model;

// INTERFACE: Defines contract for any trackable entity
// Any class that "can be tracked" must implement this
public interface Trackable {

    String getStatus();

    void updateStatus(String newStatus);

    void printTrackingHistory();
}