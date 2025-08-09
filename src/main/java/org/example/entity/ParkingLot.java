package org.example.entity;

import org.example.exception.DuplicateEntryException;
import org.example.exception.FullParkingLotException;
import org.example.exception.VehicleNotFoundException;

import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {

    private final Queue<String> availableSlots = new LinkedList<>();
    private final Map<String, ParkingDetails> parkedMap = new ConcurrentHashMap<>();
    private final Set<String> parkedSet = Collections.synchronizedSet(new HashSet<>());
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public ParkingLot(int capacity) {
        for (int i = 1; i <= capacity; i++) {
            availableSlots.add("P" + i);
        }
    }

    public synchronized ParkingDetails parkVehicle(Vehicle vehicle) throws FullParkingLotException, DuplicateEntryException {
        if (parkedSet.contains(vehicle.getVehicleNumber())) {
            throw new DuplicateEntryException("Vehicle already parked: " + vehicle.getVehicleNumber());
        }
        String slot = availableSlots.poll();
        if (slot == null) throw new FullParkingLotException("Parking lot is full");
        ParkingDetails details = new ParkingDetails(vehicle, slot, LocalDateTime.now());
        parkedMap.put(vehicle.getVehicleNumber(), details);
        parkedSet.add(vehicle.getVehicleNumber());
        System.out.println("Vehicle added: " + vehicle.getVehicleNumber() + " | Slot: " + slot + " | Entry Time: " + details.entryTime.format(formatter));
        return details;
    }

    public synchronized long unparkVehicle(String vehicleNumber) throws VehicleNotFoundException {
        ParkingDetails details = parkedMap.remove(vehicleNumber.toUpperCase());
        if (details == null) throw new VehicleNotFoundException("Vehicle not found in parking: " + vehicleNumber);
        parkedSet.remove(vehicleNumber.toUpperCase());
        availableSlots.add(details.slotId);
        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(details.entryTime, exitTime);
        long fee = details.vehicle.calculateFee(duration);
        String humanDuration = humanReadableDuration(duration);
        System.out.println("Vehicle exited: " + details.vehicle.getVehicleNumber() + " | Duration: " + humanDuration + " | Fee: ₹" + fee);
        return fee;
    }

    public ParkingDetails getParkingDetails(String vehicleNumber) {
        return parkedMap.get(vehicleNumber.toUpperCase());
    }

    public List<ParkingDetails> getAllParked() {
        return new ArrayList<>(parkedMap.values());
    }

    public int getAvailableSlotsCount() { return availableSlots.size(); }
    public int getParkedCount() { return parkedMap.size(); }

    private String humanReadableDuration(Duration duration) {
        long hours = duration.toHours();
        long minutes = duration.minusHours(hours).toMinutes();
        return hours + " hours " + minutes + " mins";
    }

    public DateTimeFormatter getFormatter() { return formatter; }

    public void exportToCSV(String path) throws IOException {
        try (FileWriter fw = new FileWriter(path)) {
            fw.append("VehicleNumber,Type,Owner,Mobile,Slot,EntryTime\n");
            for (ParkingDetails d : getAllParked()) {
                fw.append(String.join(",",
                        d.vehicle.getVehicleNumber(),
                        d.vehicle.getTypeName(),
                        d.vehicle.getOwnerName(),
                        d.vehicle.getMobileNumber(),
                        d.slotId,
                        d.entryTime.format(formatter)
                )).append('\n');
            }
            System.out.println("Exported parking summary to " + path);
        }
    }
}
