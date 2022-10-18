package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.bike.BikeRepository;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

@Component(uniqueName = "bikeLeaseService")
public class BikeLeaseService {
	private final BikeRepository bikeRepository;

	public BikeLeaseService(@Autowired(uniqueName = "bikeRepository") BikeRepository bikeRepository) {
		this.bikeRepository = bikeRepository;
	}

	public String generateUnlockCode(Bike bike, User user) {
		if (!bikeRepository.contains(bike)) {
			throw new RuntimeException("bike does not exist");
		}
		if (!bike.isInLeasingFor(user)) {
			throw new RuntimeException("cannot generate code for lease that is not owned");
		}
		return bike.generateUnlockCode();
	}
}
