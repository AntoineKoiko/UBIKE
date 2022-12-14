package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import java.util.Optional;

public class BikeLocation {

    private final Integer number;
    private Optional<Bike> bike;

    public BikeLocation(Integer number, Optional<Bike> bike) {
        this.number = number;
        this.bike = bike;
    }

    public BikeLocation(Integer number) {
        this.number = number;
        this.bike = Optional.empty();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(number).toHashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final BikeLocation bikeLocation = (BikeLocation) o;
        return new EqualsBuilder().append(number, bikeLocation.number).isEquals();
    }

    public Bike removeBike() {
        if (!hasBike()) {
            throw new BikeLocationException("Couldn't remove bike, emplacement is empty");
        }
        Bike tempBike = bike.get();
        bike = Optional.empty();
        return tempBike;
    }

    public boolean hasBike() {
        return bike.isPresent();
    }

    public void addBike(Bike bike) {
        if (hasBike()) {
            throw new BikeLocationException("Couldn't add bike, emplacement is not empty");
        }
        this.bike = Optional.of(bike);
    }

    public Integer getNumber() {
        return number;
    }

    public Optional<String> getBikeSerialNumber() {
        return bike.map(Bike::getBikeSerialNumber);
    }

    public Optional<Bike> getBike() {
        return bike;
    }
}
