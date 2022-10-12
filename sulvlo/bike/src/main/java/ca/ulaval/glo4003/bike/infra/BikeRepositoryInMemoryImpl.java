package ca.ulaval.glo4003.bike.infra;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.bike.BikeRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.util.ArrayList;

@Component(uniqueName = "bikeRepository")
public class BikeRepositoryInMemoryImpl implements BikeRepository {

	private final ArrayList<Bike> bikes;

	public BikeRepositoryInMemoryImpl(@Autowired(uniqueName = "bikes") ArrayList<Bike> bikes) {
		this.bikes = bikes;
	}

	@Override
	public void save(Bike bike) {
		bikes.add(bike);
	}
}
