package ca.ulaval.glo4003.bike.service;

import ca.ulaval.glo4003.bike.domain.pass.Pass;
import ca.ulaval.glo4003.bike.domain.trip.Trip;
import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.OrderDataService;
import ca.ulaval.glo4003.user.domain.User;

import java.security.InvalidParameterException;
import java.util.List;

@Component(uniqueName = "passService")
public class PassService {
	private final OrderDataService orderDataService;

	public PassService(@Autowired(uniqueName = "orderDataService") OrderDataService orderDataService) {
		this.orderDataService = orderDataService;
	}

	public void validatePass(User user) {
		List<Pass> usableItems = orderDataService.findUsableItems(user, Pass.class);
		if (usableItems.isEmpty()) {
			throw new InvalidParameterException("Unable to find any valid pass for this user");
		}
	}

	public void usePass(Trip trip) {
		Pass pass = orderDataService.findUsableItems(trip.getUser(), Pass.class).stream().findAny()
				.orElseThrow(() -> new RuntimeException("no valid pass for user"));
		pass.useMinutes(trip.computeInteractionTimeMinutes());
		//todo save la updated pass possiblement charger la carte du client pour sa pass (voir le paymentService dans order (SEULEMENT SI C'EST UN INSTANT BILLING)
		//idéalement avoir une strategy
	}
}
