package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;

public interface BikeReturner {
    Bike returnBike(BikeDepot bikeDepot, ReturnUserBikeDto returnUserBikeDto);
}
