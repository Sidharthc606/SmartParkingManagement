package org.example.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class User implements Role{
    private final String name;
    protected final List<String> history = new ArrayList<>();

    protected User(String name) { this.name = name; }
    @Override public String getName() { return name; }

    public void parkVehicle(Vehicle vehicle, ParkingLot lot) throws Exception {
        ParkingDetails details = lot.parkVehicle(vehicle);
        history.add("PARKED: " + vehicle.getVehicleNumber() + " @ " + details.entryTime.format(lot.getFormatter()));
    }

    public void unparkVehicle(String vehicleNumber, ParkingLot lot) throws Exception {
        long fee = lot.unparkVehicle(vehicleNumber);
        history.add("UNPARKED: " + vehicleNumber.toUpperCase() + " | Fee: ₹" + fee + " @ " + LocalDateTime.now().format(lot.getFormatter()));
    }

    public void viewHistory() {
        System.out.println("History for " + getName() + ":");
        history.forEach(System.out::println);
    }
}
