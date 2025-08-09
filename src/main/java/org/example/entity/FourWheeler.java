package org.example.entity;

import org.example.exception.InvalidMobileNumberException;
import org.example.exception.InvalidOwnerNameException;
import org.example.exception.InvalidVehicleNumberException;

import java.time.Duration;

public class FourWheeler extends Vehicle{

    private static final long RATE_PER_HOUR = 30;
    public FourWheeler(String ownerName, String vehicleNumber, String mobileNumber)
            throws InvalidOwnerNameException, InvalidVehicleNumberException, InvalidMobileNumberException {
        super(ownerName, vehicleNumber, mobileNumber);
    }

    @Override
    public long calculateFee(Duration duration) {
        long minutes = duration.toMinutes();
        long hours = minutes / 60;
        if (minutes % 60 != 0) hours += 1;
        return Math.max(20, hours * RATE_PER_HOUR);
    }

    @Override
    public String getTypeName() { return "FourWheeler"; }
}
