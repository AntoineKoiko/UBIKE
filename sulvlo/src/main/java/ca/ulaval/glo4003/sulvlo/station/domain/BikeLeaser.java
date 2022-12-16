package ca.ulaval.glo4003.sulvlo.station.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.domain.BikeLeaseDepot;
import ca.ulaval.glo4003.sulvlo.user.domain.LeaseUserBikeDto;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;

public interface BikeLeaser extends BikeReturner {
	String leaseBike(BikeLeaseDepot bikeLeaseDepot, LeaseUserBikeDto leaseUserBikeDto)
			throws BikeLocationException, StationModeException, StationRackException, BikeBatteryException,
			       LeaseException, TripException;

}
