package org.example.entity;

import org.example.exception.InvalidMobileNumberException;
import org.example.exception.InvalidOwnerNameException;
import org.example.exception.InvalidVehicleNumberException;

import java.time.Duration;

public class ElectricVehicle extends Vehicle{

    private static final long RATE_PER_HOUR = 20;
    public ElectricVehicle(String ownerName, String vehicleNumber, String mobileNumber)
            throws InvalidOwnerNameException, InvalidVehicleNumberException, InvalidMobileNumberException {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public long calculateFee(Duration duration) {
        long minutes = duration.toMinutes();
        long hours = minutes / 60;
        if (minutes % 60 != 0) hours += 1;
        long fee = hours * RATE_PER_HOUR;
        return Math.round(fee * 0.8);
    }

    @Override
    public String getTypeName() { return "Electric"; }
}
