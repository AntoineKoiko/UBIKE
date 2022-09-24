package ca.ulaval.glo4003.injection.domain.instance;

import ca.ulaval.glo4003.common.domain.util.MethodUtil;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.InjectionServiceLocator;
import ca.ulaval.glo4003.injection.domain.clazz.Component;

import java.lang.annotation.Annotation;
import java.util.Optional;
import java.util.function.Predicate;

public class ComponentInstanceMethodFactory implements ComponentInstanceFactory {
	@Override
	public Object instantiate(Component component, InjectionServiceLocator injectionServiceLocator)
			throws AppContextErrorException {
		try {
			//TODO: changer la factoryInstance si on veut avoir des factory capable d'autowired
			Object factoryInstance = component.getInstantiatingClazz().getDeclaredConstructor().newInstance();
			Predicate<Annotation> annotationPredicate = getComponentAnnotationPredicate(component.getUniqueName());
			return MethodUtil.callMethodFor(factoryInstance,
					ca.ulaval.glo4003.injection.domain.annotation.Component.class, annotationPredicate,
					component.getComponentClazz(),
					injectionServiceLocator.loadedDependenciesFor(component));
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format("No valid method for %s using: %s", component.getUniqueName(),
							injectionServiceLocator.dependenciesFor(component)));
		} catch (Exception e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format(
							"Could not call any method for %s.%n Needed %s args. %n Had %s Object loaded",
							component.getUniqueName(), injectionServiceLocator.dependenciesFor(component),
							injectionServiceLocator.getLoadedInstances()));
		}
	}

	private Predicate<Annotation> getComponentAnnotationPredicate(String componentClazzUniqueName) {
		return annotation -> Optional.ofNullable(annotation)
				.map(ca.ulaval.glo4003.injection.domain.annotation.Component.class::cast)
				.map(ca.ulaval.glo4003.injection.domain.annotation.Component::uniqueName)
				.filter(name -> !name.isBlank())
				.map(name -> name.equals(componentClazzUniqueName))
				.orElse(true);
	}
}
