package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassUsageDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.NoPaymentInfoFound;
import ca.ulaval.glo4003.sulvlo.station.domain.BikeLeaser;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import jakarta.ws.rs.NotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class User implements BikeLeaser {
	protected final List<Bike> bikes;
	protected final History history;

	protected final AccountId accountId;
	private final LeaseTokenFactory leaseTokenFactory;
	private final PassWallet passWallet;
	private final BikeActivationGenerator bikeActivationGenerator;
	private Optional<Token> leaseToken;

	public User(AccountId accountId, List<Bike> bikes, History history, LeaseTokenFactory leaseTokenFactory,
	            Optional<Token> leaseToken, PassWallet passWallet, BikeActivationGenerator bikeActivationGenerator) {
		this.accountId = accountId;
		this.bikes = bikes;
		this.history = history;
		this.leaseTokenFactory = leaseTokenFactory;
		this.leaseToken = leaseToken;
		this.passWallet = passWallet;
		this.bikeActivationGenerator = bikeActivationGenerator;
	}

	public String leaseBike(BikeLeaseDepot bikeLeaseDepot, LeaseUserBikeDto leaseUserBikeDto)
			throws BikeLocationException, StationModeException, StationRackException, BikeBatteryException,
			       LeaseException, TripException {
		Bike bike = bikeLeaseDepot.removeBikeForLease(leaseUserBikeDto.bikeLocationNumber());

		validateLeaseToken(leaseUserBikeDto.leaseTokenNumber());

		history.addTrip(bike.getBikeSerialNumber(), leaseUserBikeDto.fromStationName(), Reason.LEASE);
		bikes.add(bike);
		leaseToken = Optional.empty();
		return bike.getBikeSerialNumber();
	}

	public void validateLeaseToken(String tokenNumber) throws LeaseException {
		if (leaseToken.map(token -> !token.isValid(tokenNumber)).orElse(true)) {
			throw new LeaseException("Invalid lease token");
		}
	}

	public void generateLeaseToken() throws LeaseException {
		validateUserLease();

		Token token = leaseTokenFactory.createLeaseToken();
		leaseToken = Optional.of(token);

		bikeActivationGenerator.generateBikeActivationDocument(accountId, token.tokenNumber());
	}

	public void validateUserLease() throws LeaseException {
		if (!passWallet.hasValidPass()) {
			throw new LeaseException("No valid pass found");
		}
	}

	public Bike returnBike(BikeDepot bikeDepot, ReturnUserBikeDto returnUserBikeDto)
			throws BikeLocationException, StationRackException, StationModeException, NoPaymentInfoFound {
		Bike bike = bikes.stream()
				.filter(value -> value.isBikeSerialNumber(returnUserBikeDto.bikeSerialNumber()))
				.findFirst().orElseThrow(() -> new NotFoundException("User doesn't own this bike"));

		PassUsageDto passUsageDto = history.endTrip(bike.getBikeSerialNumber(), returnUserBikeDto.toStationName());
		passWallet.useValidPass(passUsageDto);

		bikeDepot.addBike(bike, returnUserBikeDto.locationNumber());
		bikes.remove(bike);
		return bike;
	}

	public History getHistory() {
		return history;
	}

	public AccountId getAccountId() {
		return accountId;
	}

	public PassWallet getPassWallet() {
		return passWallet;
	}

	public Optional<Token> getLeaseToken() {
		return leaseToken;
	}

	public List<String> getActiveBikeSerialNumbers() {
		return bikes.stream().map(Bike::getBikeSerialNumber).collect(Collectors.toList());
	}
}
