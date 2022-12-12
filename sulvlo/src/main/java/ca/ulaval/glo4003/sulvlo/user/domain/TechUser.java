package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.MaintenanceGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;

import java.util.List;
import java.util.Optional;

public class TechUser extends User {
    private final MaintenanceGenerator maintenanceGenerator;

    public TechUser(Idul idul, List<Bike> bikes, History history, LeaseTokenFactory leaseTokenFactory,
                    Optional<Token> leaseToken, PassWallet passWallet, BikeActivationGenerator bikeActivationGenerator,
                    MaintenanceGenerator maintenanceGenerator) {
        super(idul, bikes, history, leaseTokenFactory, leaseToken, passWallet, bikeActivationGenerator);
        this.maintenanceGenerator = maintenanceGenerator;
    }

    public void maintenanceBike(Bike bike, LeaseUserBikeDto leaseUserBikeDto) {
        history.addTrip(bike.getBikeSerialNumber(), leaseUserBikeDto.fromStationName(), Reason.MAINTENANCE);
        bikes.add(bike);
    }


    public void notifyMaintenance(String stationName) {
        maintenanceGenerator.generateMaintenanceDocument(idul, stationName);
    }
}
