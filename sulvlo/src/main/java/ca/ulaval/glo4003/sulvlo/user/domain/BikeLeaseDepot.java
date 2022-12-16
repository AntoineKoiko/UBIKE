package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;

public interface BikeLeaseDepot extends BikeDepot {
	Bike removeBikeForLease(int bikeLocationNumber)
			throws BikeBatteryException, StationModeException, StationRackException, BikeLocationException;
}
