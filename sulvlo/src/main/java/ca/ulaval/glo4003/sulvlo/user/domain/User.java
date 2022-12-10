package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Optional;

public class User {
    private final Idul idul;
    protected final List<Bike> bikes;
    protected final History history;
    private final LeaseTokenFactory leaseTokenFactory;
    private Optional<Token> leaseToken;
    private final PassWallet passWallet;

    public User(Idul idul, List<Bike> bikes, History history, LeaseTokenFactory leaseTokenFactory,
                   Token leaseToken, PassWallet passWallet) {
        this.idul = idul;
        this.bikes = bikes;
        this.history = history;
        this.leaseTokenFactory = leaseTokenFactory;
        this.leaseToken = Optional.ofNullable(leaseToken);
        this.passWallet = passWallet;
    }

    public void leaseBike(Bike bike, LeaseBikeDto leaseBikeDto) {
        validateLeaseToken(leaseBikeDto.leaseTokenNumber());
        history.addTrip(bike.getBikeSerialNumber(), leaseBikeDto.fromStationName(), Reason.LEASE);
        bikes.add(bike);
    }

    public void validateUserLease() {
        if (!passWallet.hasValidPass()) {
            throw new RuntimeException("No valid pass found");
        }
    }

    public Token generateLeaseToken(){
        validateUserLease();
        leaseToken = Optional.of(leaseTokenFactory.createLeaseToken());
        return leaseToken.get();
    }

    protected void validateLeaseToken(String tokenNumber){
        if (leaseToken.map(token -> token.isValid(tokenNumber)).orElse(false)){
            throw new InvalidParameterException("Invalid lease token");
        }
    }
    public Optional<Bike> returnBike(ReturnBikeDto returnBikeDto) {
        Optional<Bike> optionalBike = bikes.stream()
                .filter(bike -> bike.isBikeSerialNumber(returnBikeDto.bikeSerialNumber())).findFirst();
        optionalBike.ifPresent(bike ->
                history.endTrip(bike.getBikeSerialNumber(), returnBikeDto.toStationName()));
        return optionalBike;
    }

}
