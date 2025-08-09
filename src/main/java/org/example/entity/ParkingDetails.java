package org.example.entity;

import java.time.LocalDateTime;

public class ParkingDetails {

    public final Vehicle vehicle;
    public String slotId;
    public LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slotId, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.entryTime = entryTime;
    }
}
