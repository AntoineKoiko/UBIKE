package ca.ulaval.glo4003.sulvlo.user.domain;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.auth.domain.Token;
import ca.ulaval.glo4003.sulvlo.bike.domain.Bike;
import ca.ulaval.glo4003.sulvlo.bike.domain.exception.BikeBatteryException;
import ca.ulaval.glo4003.sulvlo.docgen.domain.generator.BikeActivationGenerator;
import ca.ulaval.glo4003.sulvlo.pass.domain.PassWallet;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.BikeLocationException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationModeException;
import ca.ulaval.glo4003.sulvlo.station.domain.exception.StationRackException;
import ca.ulaval.glo4003.sulvlo.trip.domain.History;
import ca.ulaval.glo4003.sulvlo.trip.domain.Reason;
import ca.ulaval.glo4003.sulvlo.trip.domain.TripException;
import ca.ulaval.glo4003.sulvlo.user.domain.exception.LeaseException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.function.Executable;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static ca.ulaval.glo4003.sulvlo.account.domain.AccountValidDataHelper.getAccountId;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserTest {
	@Mock
	private History history;
	private AccountId accountId;
	private LeaseTokenFactory leaseTokenFactory = new LeaseTokenFactory();
	@Mock
	private PassWallet passWallet;
	@Mock
	private BikeActivationGenerator bikeActivationGenerator;
	private List<Bike> bikes;
	private Optional<Token> leaseToken;
	private User user;

	@BeforeEach
	void setUp() {
		accountId = getAccountId();
		bikes = new ArrayList<>();
		leaseToken = Optional.of(mock(Token.class));
		user = new User(accountId, bikes, history, leaseTokenFactory, leaseToken, passWallet, bikeActivationGenerator);
	}

	@Test
	void givenValidPassInPassWallet_whenGenerateLeaseToken_thenUserHasLeaseToken() throws LeaseException {
		//given
		when(passWallet.hasValidPass()).thenReturn(true);
		//when
		user.generateLeaseToken();
		//then
		Assertions.assertTrue(user.getLeaseToken().isPresent());
	}

	@Test
	void givenValidPassInPassWallet_whenGenerateLeaseToken_thenGenerateBikeActivationDocument() throws LeaseException {
		//given
		when(passWallet.hasValidPass()).thenReturn(true);
		//when
		user.generateLeaseToken();
		//then
		verify(bikeActivationGenerator).generateBikeActivationDocument(accountId,
				user.getLeaseToken().get().tokenNumber());
	}

	@Test
	void givenNoValidPassInPassWallet_whenGenerateLeaseToken_thenLeaseException() {
		//given
		when(passWallet.hasValidPass()).thenReturn(false);
		//when
		Executable generateLeaseToken = () -> user.generateLeaseToken();
		//then
		Assertions.assertThrows(LeaseException.class, generateLeaseToken);
	}

	@Test
	void givenTokenNumberAndTokenIsValidWithSameNumber_whenValidateLeaseToken_thenTokenNumberIsValid() {
		String tokenNumber = UUID.randomUUID().toString();
		when(leaseToken.get().isValid(tokenNumber)).thenReturn(true);
		//when
		Executable validateLeaseToken = () -> user.validateLeaseToken(tokenNumber);
		//then
		Assertions.assertDoesNotThrow(validateLeaseToken);
	}

	@Test
	void givenTokenNumberAndTokenIsInValidWithSameNumber_whenValidateLeaseToken_thenLeaseException() {
		String tokenNumber = UUID.randomUUID().toString();
		when(leaseToken.get().isValid(tokenNumber)).thenReturn(false);
		//when
		Executable validateLeaseToken = () -> user.validateLeaseToken(tokenNumber);
		//then
		Assertions.assertThrows(LeaseException.class, validateLeaseToken);
	}

	@Test
	void givenValidTokenAndBikeAtDepot_whenLeaseBike_thenGetBikeSerialNumber()
			throws TripException, BikeLocationException, LeaseException, StationModeException, StationRackException,
			       BikeBatteryException {
		//given
		when(leaseToken.get().isValid(any())).thenReturn(true);
		BikeLeaseDepot bikeLeaseDepot = mock(BikeLeaseDepot.class);
		Bike bike = mockBikeAtDepot(bikeLeaseDepot);
		LeaseUserBikeDto leaseUserBikeDto =
				new LeaseUserBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		//when
		String leaseBikeNumber = user.leaseBike(bikeLeaseDepot, leaseUserBikeDto);
		//then
		Assertions.assertEquals(bike.getBikeSerialNumber(), leaseBikeNumber);
	}

	private static Bike mockBikeAtDepot(BikeLeaseDepot bikeLeaseDepot)
			throws BikeLocationException, StationModeException, StationRackException, BikeBatteryException {
		Bike bike = mock(Bike.class);
		when(bike.getBikeSerialNumber()).thenReturn(UUID.randomUUID().toString());
		when(bikeLeaseDepot.removeBikeForLease(anyInt())).thenReturn(bike);
		return bike;
	}

	@Test
	void givenValidTokenAndBikeAtDepot_whenLeaseBike_thenBikeIsAddedToUserBikes()
			throws BikeLocationException, StationModeException, StationRackException, BikeBatteryException,
			       TripException, LeaseException {
		//given
		when(leaseToken.get().isValid(any())).thenReturn(true);
		BikeLeaseDepot bikeLeaseDepot = mock(BikeLeaseDepot.class);
		mockBikeAtDepot(bikeLeaseDepot);
		LeaseUserBikeDto leaseUserBikeDto =
				new LeaseUserBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		//when
		user.leaseBike(bikeLeaseDepot, leaseUserBikeDto);
		//then
		Assertions.assertEquals(1, bikes.size());
	}

	@Test
	void givenValidTokenAndBikeAtDepot_whenLeaseBike_thenTripIsAddedToHistory()
			throws BikeLocationException, StationModeException, StationRackException, BikeBatteryException,
			       TripException, LeaseException {
		//given
		when(leaseToken.get().isValid(any())).thenReturn(true);
		BikeLeaseDepot bikeLeaseDepot = mock(BikeLeaseDepot.class);
		Bike bike = mockBikeAtDepot(bikeLeaseDepot);
		LeaseUserBikeDto leaseUserBikeDto =
				new LeaseUserBikeDto(UUID.randomUUID().toString(), UUID.randomUUID().toString(), 2);
		//when
		user.leaseBike(bikeLeaseDepot, leaseUserBikeDto);
		//then
		verify(history).addTrip(bike.getBikeSerialNumber(), leaseUserBikeDto.fromStationName(), Reason.LEASE);
	}
}