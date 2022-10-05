package ca.ulaval.glo4003.sulvlo.distribution;

import ca.ulaval.glo4003.distribution.domain.Distributor;
import ca.ulaval.glo4003.distribution.domain.EmailLoggerDistributor;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.locator.domain.annotation.InjectionFactory;

import java.util.List;

@InjectionFactory
public class DistributionInjectionFactory {
	@Component(uniqueName = "distributors")
	public List<Distributor> createDistributors() {
		return List.of(new EmailLoggerDistributor());
	}
}
