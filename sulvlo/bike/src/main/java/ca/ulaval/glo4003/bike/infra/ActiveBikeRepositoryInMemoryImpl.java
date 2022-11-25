package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

import java.util.List;

@Component(uniqueName = "activeBikeRepository")
public class ActiveBikeRepositoryInMemoryImpl implements ActiveBikeRepository {

	private final List<Bike> bikes;

	public ActiveBikeRepositoryInMemoryImpl(@Autowired(uniqueName = "bikes") List<Bike> bikes) {
		this.bikes = bikes;
	}

	@Override
	public void save(Bike bike) {
		bikes.add(bike);
	}

	@Override
	public boolean contains(Bike bike) {
		return bikes.contains(bike);
	}

	@Override
	public Bike findActiveBikeForUser(User user) {
		return bikes.stream().filter(bike -> bike.isInLeasingFor(user)).findFirst()
				.orElseThrow(() -> new RuntimeException("No active bike for user"));
	}

	@Override
	public void remove(Bike returningBike) {
		bikes.remove(returningBike);
	}

	@Override
	public Bike findById(String id) {
		return bikes.stream().filter(bike -> bike.getId().equals(id)).findFirst().orElse(null);
	}
}
