package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Set;

public class BikeRack {
    private final Set<BikeLocation> bikeLocations;

    public BikeRack(Set<BikeLocation> bikeLocations) {
        this.bikeLocations = bikeLocations;
    }

    public Bike removeBike(int bikeLocationNumber) {
        BikeLocation bikeLocation = getBikeLocationAt(bikeLocationNumber);
        return bikeLocation.removeBike();
    }

    public void addBike(int emplacementNumber, Bike bike) {
        BikeLocation bikeLocation = getBikeLocationAt(emplacementNumber);
        if (bikeLocation.hasBike()) {
            throw new InvalidParameterException("Couldn't depose, bikeLocation is not empty");
        }
        bikeLocation.addBike(bike);
    }

    private BikeLocation getBikeLocationAt(int bikeLocationNumber) {
        return bikeLocations.stream().filter(bikeLocation -> bikeLocation.getNumber().equals(bikeLocationNumber))
                .findFirst().orElseThrow(() -> new RuntimeException("Nothing can be found at this locationNumber"));
    }

    public int getCapacity(){
        return (int) bikeLocations.stream().filter(bikeLocation -> !bikeLocation.hasBike()).count();
    }

}
