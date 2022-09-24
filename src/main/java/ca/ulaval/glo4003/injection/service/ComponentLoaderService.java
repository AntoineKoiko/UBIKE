package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.AutowiredClazz;
import ca.ulaval.glo4003.injection.domain.ComponentClazz;

import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.sql.Array;
import java.util.*;
import java.util.stream.Collectors;

public class ComponentLoaderService {
	public List<Object> loadComponents(Map<ComponentClazz, List<AutowiredClazz>> componentClazzWithDependencies)
			throws AppContextErrorException {
		List<Object> loadedComponents = new ArrayList<>();
		for (ComponentClazz component : componentClazzWithDependencies.keySet()) {
			Class<?>[] dependenciesToHave =
					componentClazzWithDependencies.get(component).stream().map(AutowiredClazz::getAutowired)
							.toArray(Class<?>[]::new);
			Class<?> clazzToLoad = component.getComponentClazz();
			loadClazz(loadedComponents, component, dependenciesToHave, clazzToLoad);
		}
		return loadedComponents;
	}

	private void loadClazz(List<Object> loadedComponents, ComponentClazz component, Class<?>[] dependenciesToHave,
	                       Class<?> clazzToLoad) throws AppContextErrorException {
		try {
			if (dependenciesToHave.length == 0) {
				loadedComponents.add(clazzToLoad.getDeclaredConstructor()
						.newInstance());
			} else {
				Constructor<?> constructors = Arrays.stream(clazzToLoad.getDeclaredConstructors())
						.filter(constructor -> Arrays.stream(constructor.getParameters()).allMatch(
								parameter -> Arrays.stream(dependenciesToHave).toList().contains(parameter.getType())))
						.findFirst()
						.orElseThrow(NoSuchMethodException::new);
				List<Parameter> parametersOrder = Arrays.stream(constructors.getParameters()).toList();
				List<?> objects = loadedComponents.stream().map(loadedComponent -> Arrays.stream(dependenciesToHave)
								.filter(dependency -> dependency.isInstance(loadedComponent))
								.map(dependency -> dependency.cast(loadedComponent)).findFirst().orElse(null))
						.filter(Objects::nonNull).toList();
				ArrayList<Object> argsOrdered = new ArrayList<>();
				parametersOrder.forEach(
						parameter -> argsOrdered.add(
								objects.stream().filter(o -> parameter.getType().isInstance(
										o)).findFirst().orElse(null)));
				loadedComponents.add(constructors.newInstance(argsOrdered.toArray()));
			}
		} catch (NoSuchMethodException e) {
			throw new AppContextErrorException(
					String.format("No valid constructor for %s using: %s", component.getName(),
							Arrays.toString(dependenciesToHave)));
		} catch (Exception e) {
			throw new AppContextErrorException(
					String.format(
							"Could not call any constructor for %s.%n Needed %s Autowired. %n Had %s Object loaded",
							component.getName(), Arrays.toString(dependenciesToHave), loadedComponents));
		}
	}
}
