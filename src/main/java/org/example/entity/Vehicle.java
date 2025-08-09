package org.example.entity;

import org.example.exception.InvalidMobileNumberException;
import org.example.exception.InvalidOwnerNameException;
import org.example.exception.InvalidVehicleNumberException;

import java.time.Duration;
import java.util.Objects;

public abstract class Vehicle {

    private String ownerName;
    private String vehicleNumber;
    private String mobileNumber;

    private static final String OWNER_REGEX = "^[A-Za-z ]+$";
    private static final String VEHICLE_REGEX = "^[A-Z]{2}\\d{2}[A-Z]{2}\\d{4}$";
    private static final String MOBILE_REGEX = "^\\d{10}$";

    public Vehicle(String ownerName,String vehicleNumber,String mobileNumber)
            throws InvalidOwnerNameException, InvalidVehicleNumberException, InvalidMobileNumberException {
        validateOwner(ownerName);
        validateVehicleNumber(vehicleNumber);
        validateMobile(mobileNumber);
        this.ownerName = ownerName.trim();
        this.vehicleNumber = vehicleNumber.trim().toUpperCase();
        this.mobileNumber = mobileNumber.trim();
    }

    private void validateOwner(String name) throws InvalidOwnerNameException {
        if (name == null || !name.matches(OWNER_REGEX))
            throw new InvalidOwnerNameException("Owner name must contain only alphabets and spaces");
    }
    private void validateVehicleNumber(String vnum) throws InvalidVehicleNumberException {
        if (vnum == null || !vnum.trim().toUpperCase().matches(VEHICLE_REGEX))
            throw new InvalidVehicleNumberException("Invalid vehicle number. Expected format: XX00XX0000 e.g. MH12AB1234");
    }
    private void validateMobile(String mobile) throws InvalidMobileNumberException {
        if (mobile == null || !mobile.trim().matches(MOBILE_REGEX))
            throw new InvalidMobileNumberException("Invalid mobile number. Expected 10 digits");
    }

    public String getOwnerName() { return ownerName; }
    public String getVehicleNumber() { return vehicleNumber; }
    public String getMobileNumber() { return mobileNumber; }

    public abstract long calculateFee(Duration duration);
    public abstract String getTypeName();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(vehicleNumber.toUpperCase(), vehicle.vehicleNumber.toUpperCase());
    }

    @Override
    public int hashCode() {
        return Objects.hash(vehicleNumber.toUpperCase());
    }

    @Override
    public String toString() {
        return vehicleNumber + " (" + getTypeName() + ") - Owner: " + ownerName;
    }

}
