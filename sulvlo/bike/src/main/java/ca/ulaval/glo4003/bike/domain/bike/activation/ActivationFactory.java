package ca.ulaval.glo4003.bike.domain.bike.activation;

import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.user.domain.User;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.stream.IntStream;

@Component(uniqueName = "activationFactory")
public class ActivationFactory {
	private static final int TOKEN_MAX_VALID_MINUTES = 1;
	private static final int MINIMUM_NUMBERS = 5;
	private static final int MAXIMUM_NUMBER = 10;


	public Activation createActivation(User user) {
		return new Activation(generateTokenNumber(), TOKEN_MAX_VALID_MINUTES, LocalDateTime.now(), user);
	}

	private String generateTokenNumber() {
		Random random = new Random();
		int numberOfNumbers = random.nextInt(MAXIMUM_NUMBER - MINIMUM_NUMBERS) + MINIMUM_NUMBERS;
		return IntStream.range(0, numberOfNumbers).mapToObj(val -> random.nextInt(9))
				.map(Object::toString).reduce("", String::concat);

	}
}
