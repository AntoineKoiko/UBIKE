package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.auth.domain.AuthRepository;
import ca.ulaval.glo4003.auth.service.AuthService;
import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.health.domain.HealthCheckablePersistence;
import ca.ulaval.glo4003.health.service.HealthService;
import ca.ulaval.glo4003.user.domain.UserFactory;
import ca.ulaval.glo4003.user.domain.UserRepository;
import ca.ulaval.glo4003.user.service.UserService;

import java.util.ArrayList;
import java.util.List;

public class ServiceFactory {

	public List<Object> createServices(AppContext appContext) throws AppContextErrorException {
		ArrayList<Object> services = new ArrayList<>();
		UserRepository userRepository = appContext.fetchContextSingleton(UserRepository.class);
		AuthRepository authRepository = appContext.fetchContextSingleton(AuthRepository.class);
		AuthService authService = new AuthService(authRepository);
		services.add(authService);
		services.add(new UserService(new UserFactory(userRepository), userRepository, authService));
		services.add(new HealthService(appContext.fetchContextList(HealthCheckablePersistence.class, false)));
		return services;
	}
}
