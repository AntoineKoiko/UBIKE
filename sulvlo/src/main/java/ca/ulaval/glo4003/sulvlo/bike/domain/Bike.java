package ca.ulaval.glo4003.sulvlo.bike.domain;

public class Bike {
    private final String bikeSerialNumber;
    private static final double MINIMAL_LEASE_CHARGE = 0.2;
    private final BikeBatteryHub bikeBatteryHub;

    public Bike(String bikeSerialNumber, BikeBatteryHub bikeBatteryHub) {
        this.bikeSerialNumber = bikeSerialNumber;
        this.bikeBatteryHub = bikeBatteryHub;
    }
    public boolean isBikeSerialNumber(String otherBikeSerialNumber) {
        return bikeSerialNumber.equalsIgnoreCase(otherBikeSerialNumber);
    }

    public String getBikeSerialNumber() {
        return bikeSerialNumber;
    }

    public void validateLease() {
        if (bikeBatteryHub.computeCharge(bikeSerialNumber) < MINIMAL_LEASE_CHARGE) {
            throw new RuntimeException("Could not lease bike: low bikeBatteryHub");
        }
    }
}
