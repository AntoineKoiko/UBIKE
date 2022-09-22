package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.common.domain.AppContext;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.ArrayList;

public class AppContextFactory {
	private final RepositoryFactory repositoryFactory;
	private final ServiceFactory serviceFactory;
	private final AssemblerFactory assemblerFactory;

	public AppContextFactory(RepositoryFactory repositoryFactory, ServiceFactory serviceFactory,
	                         AssemblerFactory assemblerFactory) {
		this.repositoryFactory = repositoryFactory;
		this.serviceFactory = serviceFactory;
		this.assemblerFactory = assemblerFactory;
	}

	public AppContext createAppContext() throws AppContextErrorException {
		AppContext appContext = new AppContext(new ArrayList<>());
		//domain layer
		appContext.addToContext(repositoryFactory.createRepositories());
		//service layer
		appContext.addToContext(serviceFactory.createServices(appContext));
		//API layer
		appContext.addToContext(assemblerFactory.createAssemblers());
		return appContext;
	}
}
