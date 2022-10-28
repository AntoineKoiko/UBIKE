package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.user.domain.Identification;
import ca.ulaval.glo4003.user.domain.LoginInfo;
import ca.ulaval.glo4003.user.domain.User;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(MockitoExtension.class)
class ActiveBikeRepositoryInMemoryImplTest {

	private ActiveBikeRepository activeBikeRepository;
	private List<Bike> bikes;

	@BeforeEach
	void givenActiveBikeRepository() {
		bikes = new ArrayList<>();
		activeBikeRepository = new ActiveBikeRepositoryInMemoryImpl(bikes);
	}

	@Test
	void givenAnyBike_whenSave_thenBikeIsAddedToBikes() {
		//given
		Bike bike = Mockito.mock(Bike.class);
		//when
		activeBikeRepository.save(bike);
		//then
		Assertions.assertTrue(bikes.contains(bike));
	}

	@Test
	void givenBike_whenContains_thenIsContained() {
		//given
		Bike bike = Mockito.mock(Bike.class);
		bikes.add(bike);
		//when
		boolean contains = activeBikeRepository.contains(bike);
		//then
		Assertions.assertTrue(contains);
	}

	@Test
	void givenBikeForUser_whenFindActiveBikeForUser_thenBikeForUserIsRetrieved() {
		//given
		Bike bike = Mockito.mock(Bike.class);
		Mockito.when(bike.isInLeasingFor(Mockito.any(User.class))).thenReturn(true);
		bikes.add(bike);
		//when
		Bike activeBikeForUser = activeBikeRepository.findActiveBikeForUser(
				new User(Mockito.mock(LoginInfo.class), Mockito.mock(Identification.class)));
		//then
		Assertions.assertEquals(bike, activeBikeForUser);
	}

	@Test
	void givenBike_whenRemove_thenBikeIsRemoved() {
		//given
		Bike bike = Mockito.mock(Bike.class);
		bikes.add(bike);
		//when
		activeBikeRepository.remove(bike);
		//then
		Assertions.assertFalse(bikes.contains(bike));
	}
}