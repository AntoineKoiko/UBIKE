package ca.ulaval.glo4003.app.env;

import ca.ulaval.glo4003.app.api.AssemblerFactory;
import ca.ulaval.glo4003.app.infra.RepositoryFactory;
import ca.ulaval.glo4003.app.service.ServiceFactory;
import ca.ulaval.glo4003.common.dto.AppContextDto;

import java.util.ArrayList;

public class AppContextDtoFactory {
	private final RepositoryFactory repositoryFactory;
	private final ServiceFactory serviceFactory;
	private final AssemblerFactory assemblerFactory;

	public AppContextDtoFactory(RepositoryFactory repositoryFactory, ServiceFactory serviceFactory, AssemblerFactory assemblerFactory) {
		this.repositoryFactory = repositoryFactory;
		this.serviceFactory = serviceFactory;
		this.assemblerFactory = assemblerFactory;
	}

	public AppContextDto createAppContext() {
		AppContextDto appContextDto = new AppContextDto(new ArrayList<>());
		appContextDto.addToContext(repositoryFactory.createRepository());
		appContextDto.addToContext(assemblerFactory.createAssembler());
		appContextDto.addToContext(serviceFactory.createService(appContextDto));
		return appContextDto;
	}
}
