package ca.ulaval.glo4003.passe.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.order.service.OrderDataService;
import ca.ulaval.glo4003.passe.domain.Pass;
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
			//throw new RuntimeException(); //TODO lancer exception pour nos usable pass found for user
			throw new InvalidParameterException("Unable to find any valid pass for this user");
		}
	}
}
