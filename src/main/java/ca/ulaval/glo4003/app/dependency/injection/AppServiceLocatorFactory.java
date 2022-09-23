package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.common.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.ArrayList;

public class AppServiceLocatorFactory {
	private final RepositoryFactory repositoryFactory;
	private final ServiceFactory serviceFactory;
	private final AssemblerFactory assemblerFactory;

	public AppServiceLocatorFactory(RepositoryFactory repositoryFactory, ServiceFactory serviceFactory,
	                                AssemblerFactory assemblerFactory) {
		this.repositoryFactory = repositoryFactory;
		this.serviceFactory = serviceFactory;
		this.assemblerFactory = assemblerFactory;
	}

	public AppServiceLocator createAppContext() throws AppContextErrorException {
		AppServiceLocator appServiceLocator = new AppServiceLocator(new ArrayList<>());
		//domain layer
		appServiceLocator.addToContext(repositoryFactory.createRepositories());
		//service layer
		appServiceLocator.addToContext(serviceFactory.createServices(appServiceLocator));
		//API layer
		appServiceLocator.addToContext(assemblerFactory.createAssemblers());
		return appServiceLocator;
	}
}
