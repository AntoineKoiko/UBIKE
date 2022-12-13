package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;

public interface BikeDepot {
    void addBike(Bike bike, int bikeLocationNumber);

}
