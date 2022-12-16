package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.MaintenanceGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeMaintainer;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;

import java.util.List;
import java.util.Optional;

public class TechUser extends User implements BikeMaintainer {
	private final MaintenanceGenerator maintenanceGenerator;

	public TechUser(AccountId accountId, List<Bike> bikes, History history, LeaseTokenFactory leaseTokenFactory,
	                Optional<Token> leaseToken, PassWallet passWallet, BikeActivationGenerator bikeActivationGenerator,
	                MaintenanceGenerator maintenanceGenerator) {
		super(accountId, bikes, history, leaseTokenFactory, leaseToken, passWallet, bikeActivationGenerator);
		this.maintenanceGenerator = maintenanceGenerator;
	}

	public List<String> maintenanceBike(BikeMaintenanceDepot bikeMaintenanceDepot, String fromStationName,
	                                    List<Integer> bikeLocations)
			throws TripException, BikeLocationException, StationRackException, BikeBatteryException {
		List<Bike> bikes = bikeMaintenanceDepot.removeBikeForMaintenance(bikeLocations);
		for (Bike bike : bikes) {
			history.addTrip(bike.getBikeSerialNumber(), fromStationName, Reason.MAINTENANCE);
			this.bikes.add(bike);
		}
		return bikes.stream().map(Bike::getBikeSerialNumber).toList();
	}


	public void notifyMaintenance(String stationName) {
		maintenanceGenerator.generateMaintenanceDocument(accountId, stationName);
	}
}
