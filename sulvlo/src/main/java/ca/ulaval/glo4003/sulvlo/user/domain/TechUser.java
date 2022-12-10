package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.pass.domain.Pass;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.pass.domain.WhitePass;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Optional;

public class TechUser extends User{
    private static final Logger LOGGER = LoggerFactory.getLogger(TechUser.class);

    public TechUser(Idul idul, List<Bike> bikes, History history, LeaseTokenFactory leaseTokenFactory, Token leaseToken, PassWallet passWallet) {
        super(idul, bikes, history, leaseTokenFactory, leaseToken, passWallet);
    }

    public void maintenanceBike(Bike bike, LeaseBikeDto leaseBikeDto) {
        history.addTrip(bike.getBikeSerialNumber(), leaseBikeDto.fromStationName(), Reason.MAINTENANCE);
        bikes.add(bike);
    }

    @Override
    protected void validateLeaseToken(String tokenNumber) {
        try {
            super.validateLeaseToken(tokenNumber);
        }catch (InvalidParameterException e){
            LOGGER.info("Tech did not have a lease token, but bike was leased anyway");
        }
    }


}
