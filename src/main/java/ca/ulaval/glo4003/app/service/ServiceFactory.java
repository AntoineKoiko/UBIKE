package ca.ulaval.glo4003.app.service;

import ca.ulaval.glo4003.common.dto.AppContextDto;
import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;
import ca.ulaval.glo4003.health.service.HealthService;
import ca.ulaval.glo4003.user.domain.factory.UserFactory;
import ca.ulaval.glo4003.user.domain.persitence.UserRepository;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.ArrayList;
import java.util.List;

public class ServiceFactory {

	public List<Object> createService(AppContextDto appContextDto) {
		ArrayList<Object> services = new ArrayList<>();
		UserRepository userRepository = appContextDto.fetchContextSingleton(UserRepository.class);
		services.add(new UserService(new UserFactory(userRepository), userRepository));
		services.add(new HealthService(appContextDto.fetchContextList(HealthCheckablePersistence.class)));
		return services;
	}
}
