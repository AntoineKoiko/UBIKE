package ca.ulaval.glo4003.bike.domain.bike;

import ca.ulaval.glo4003.bike.domain.bike.battery.BikeBattery;
import ca.ulaval.glo4003.bike.domain.interaction.Depot;
import ca.ulaval.glo4003.bike.domain.interaction.UserBikeInteraction;
import ca.ulaval.glo4003.locator.domain.annotation.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component(uniqueName = "bikeFactory")
public class BikeFactory {
	private static final double INITIAL_CHARGE_PERCENT = 0.8;

	public Bike createBike() {
		BikeBattery bikeBattery = new BikeBattery(INITIAL_CHARGE_PERCENT);
		List<UserBikeInteraction> userBikeInteractions = new ArrayList<>();
		userBikeInteractions.add(new Depot(LocalDateTime.now(), null, true));
		return new Bike(bikeBattery, userBikeInteractions);
	}
}
