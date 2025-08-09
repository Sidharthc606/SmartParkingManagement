package org.example.entity;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Admin extends User{

    public Admin(String name) { super(name); }

    public void viewAllParked(ParkingLot lot) {
        System.out.println("\nVehicles currently parked:");
        List<ParkingDetails> list = lot.getAllParked();
        int i = 1;
        for (ParkingDetails d : list) {
            System.out.println(i++ + ". " + d.vehicle.getVehicleNumber() + " (" + d.vehicle.getTypeName() + ") - Since: " + d.entryTime.format(DateTimeFormatter.ofPattern("hh:mm a, yyyy-MM-dd")) + " | Slot: " + d.slotId);
        }
    }

    public void generateReport(ParkingLot lot) {
        System.out.println("\n[Admin Report]");
        List<ParkingDetails> list = lot.getAllParked();
        System.out.println("- Total Vehicles Parked: " + list.size());
        Map<String, Long> countByType = list.stream().collect(Collectors.groupingBy(d -> d.vehicle.getTypeName(), Collectors.counting()));
        countByType.forEach((k, v) -> System.out.println("- " + k + " Vehicles: " + v));

        // Filter all 2-wheelers parked for more than 3 hours
        long twoWheelersOver3 = list.stream()
                .filter(d -> d.vehicle instanceof TwoWheeler)
                .filter(d -> Duration.between(d.entryTime, LocalDateTime.now()).toHours() >= 3)
                .count();
        System.out.println("- 2-Wheelers > 3 hours: " + twoWheelersOver3);
    }

    public void exportSummaryToCSV(ParkingLot lot, String path) {
        try {
            lot.exportToCSV(path);
        } catch (IOException e) {
            System.err.println("Failed to export CSV: " + e.getMessage());
        }
    }
}
