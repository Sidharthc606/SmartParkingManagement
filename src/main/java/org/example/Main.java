package org.example;

import org.example.entity.*;
import org.example.exception.VehicleNotFoundException;

import java.time.LocalDateTime;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot(5);

        User sid = new RegularUser("sid");
        Admin admin = new Admin("Admin");

        try {
            // Park vehicles
            Vehicle v1 = new FourWheeler("Sidharth Chaudhary", "MH12AB1234", "9876543210");
            sid.parkVehicle(v1, parkingLot);

            Vehicle v2 = new ElectricVehicle("Jai Verma", "MH14XY5678", "9123456780");
            sid.parkVehicle(v2, parkingLot);

            Vehicle v3 = new TwoWheeler("Karan", "MH01CD0001", "9988776655");
            sid.parkVehicle(v3, parkingLot);

            // Simulate some time by manipulating entry times for demo
            parkingLot.getParkingDetails("MH01CD0001").entryTime = LocalDateTime.now().minusHours(4).minusMinutes(10);
            parkingLot.getParkingDetails("MH12AB1234").entryTime = LocalDateTime.now().minusHours(1).minusMinutes(45);

            // Admin view
            admin.viewAllParked(parkingLot);

            // Generate report
            admin.generateReport(parkingLot);

            // User exits vehicle
            sid.unparkVehicle("MH12AB1234", parkingLot);

            // Try invalid exit
            try {
                sid.unparkVehicle("MH00ZZ9999", parkingLot);
            } catch (VehicleNotFoundException ex) {
                System.out.println("Expected error: " + ex.getMessage());
            }

            // Export summary CSV
            admin.exportSummaryToCSV(parkingLot, "parking_summary.csv");


        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}