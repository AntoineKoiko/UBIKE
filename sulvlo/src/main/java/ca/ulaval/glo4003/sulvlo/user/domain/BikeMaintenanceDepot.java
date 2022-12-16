package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;

import java.util.List;

public interface BikeMaintenanceDepot extends BikeDepot {
	List<Bike> removeBikeForMaintenance(List<Integer> bikeLocationNumbers)
			throws BikeBatteryException, StationRackException, BikeLocationException;
}
