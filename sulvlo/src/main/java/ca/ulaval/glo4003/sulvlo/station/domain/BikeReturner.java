package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.ReturnUserBikeDto;

public interface BikeReturner {
	Bike returnBike(BikeDepot bikeDepot, ReturnUserBikeDto returnUserBikeDto)
			throws BikeLocationException, StationRackException, StationModeException, NoPaymentInfoFound;
}
