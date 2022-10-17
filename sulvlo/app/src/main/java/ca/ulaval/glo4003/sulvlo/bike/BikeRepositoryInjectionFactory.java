package ca.ulaval.glo4003.sulvlo.bike;

import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.bike.domain.bike.activation.Activation;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@InjectionFactory
public class BikeRepositoryInjectionFactory {
	@Component(uniqueName = "activations")
	public Map<String, Activation> createActivations() {
		return new HashMap<>();
	}

	@Component(uniqueName = "bikes")
	public List<Bike> createBikes() {
		return new ArrayList<>();
	}
}
