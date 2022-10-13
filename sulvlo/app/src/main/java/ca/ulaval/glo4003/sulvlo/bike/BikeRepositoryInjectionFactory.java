package ca.ulaval.glo4003.sulvlo.bike;

import ca.ulaval.glo4003.bike.domain.activation.Activation;
import ca.ulaval.glo4003.bike.domain.bike.Bike;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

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
		return List.of();
	}
	//TODO Ajouter les velos qui vont etres créer en fonctions des stations
}
