package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.ActiveBikeRepository;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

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
}
