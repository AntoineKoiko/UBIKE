package ca.ulaval.glo4003.injection.domain.instance;

import ca.ulaval.glo4003.common.domain.util.ConstructorUtil;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;

public class ComponentInstanceConstructorFactory implements ComponentInstanceFactory {
	@Override
	public Object instantiate(Component component, InjectionServiceLocator injectionServiceLocator)
			throws AppContextErrorException {
		try {
			return ConstructorUtil.callConstructorFor(component.getInstantiatingClazz(),
					injectionServiceLocator.loadedDependenciesFor(component));
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format("No valid constructor for %s using: %s", component.getUniqueName(),
							injectionServiceLocator.dependenciesFor(component)));
		} catch (Exception e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format(
							"Could not call any constructor for %s.%n Needed %s Autowired. %n Had %s Object loaded",
							component.getUniqueName(), injectionServiceLocator.dependenciesFor(component),
							injectionServiceLocator.getLoadedInstances()));
		}
	}
}
