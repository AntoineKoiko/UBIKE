package ca.ulaval.glo4003.app.dependency.injection;

import ca.ulaval.glo4003.common.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;

import java.util.ArrayList;
import ca.ulaval.glo4003.app.dependency.injection.test.Autowire;
import ca.ulaval.glo4003.app.dependency.injection.test.Component;
import ca.ulaval.glo4003.app.dependency.injection.test.ReflectiveUtil;
import ca.ulaval.glo4003.common.domain.AppServiceLocator;
import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import com.google.common.reflect.ClassPath;

import java.lang.reflect.Field;
import java.util.*;
import java.util.stream.Collectors;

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
		test();
		AppServiceLocator appServiceLocator = new AppServiceLocator(new ArrayList<>());
		//domain layer
		appServiceLocator.addToContext(repositoryFactory.createRepositories());
		//service layer
		appServiceLocator.addToContext(serviceFactory.createServices(appServiceLocator));
		//API layer
		appServiceLocator.addToContext(assemblerFactory.createAssemblers());
		return appServiceLocator;
	}

	private void test() {
		try {
			String pkgRoot = "ca.ulaval.glo4003";
			Map<? extends Class<?>, List<? extends Class<?>>> dependencyMap =
					ClassPath.from(ClassLoader.getSystemClassLoader())
							.getAllClasses()
							.stream()
							.filter(classInfo -> classInfo.getPackageName().contains(pkgRoot))
							.map(ClassPath.ClassInfo::load)
							.filter(clazz -> Objects.nonNull(clazz.getAnnotation(Component.class)))
							.distinct()
							.collect(Collectors.toMap(aClass -> aClass,
									aClazz -> ReflectiveUtil.findAnnotatedFields(aClazz, Autowire.class).stream().map(
											Field::getType).toList()));
			List<Class<?>> creationOrder = new ArrayList<>(dependencyMap.keySet().stream().toList());
			sortOrderCreation(creationOrder, creationOrder.stream().collect(Collectors.toMap(v -> v, v -> false)),
					dependencyMap, new ArrayList<>());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void sortOrderCreation(List<Class<?>> creationOrder,
	                               Map<Class<?>, Boolean> clazzByOrderStatus,
	                               Map<? extends Class<?>, List<? extends Class<?>>> dependencyMap,
	                               List<Class<?>> callback)
			throws AppContextErrorException {
		Class<?> clazzToOrder = creationOrder.stream()
				.filter(clazz -> !clazzByOrderStatus.get(clazz))
				.findFirst().orElse(null);
		if (Objects.nonNull(clazzToOrder)) {
			callback.add(clazzToOrder);
			checkCallBack(callback);
			List<? extends Class<?>> dependencies = dependencyMap.get(clazzToOrder);
			int clazzToValidateIndex = creationOrder.indexOf(clazzToOrder);
			afterDependencies(creationOrder, clazzToValidateIndex, dependencies).forEach(dependency -> {
				creationOrder.remove(dependency);
				creationOrder.add(clazzToValidateIndex, dependency);
				clazzByOrderStatus.replace(dependency, false);
			});
			clazzByOrderStatus.replace(clazzToOrder, true);
			sortOrderCreation(creationOrder, clazzByOrderStatus, dependencyMap, callback);
		}
	}

	private void checkCallBack(List<Class<?>> callback) throws AppContextErrorException {
		if (callback.size() > 4) {
			Class<?> newItem = callback.get(callback.size() - 1);
			Class<?> lastItem = callback.get(callback.size() - 2);
			Class<?> oldNewItem = callback.get(callback.size() - 3);
			Class<?> oldLastItem = callback.get(callback.size() - 4);
			if (newItem.equals(oldNewItem) && lastItem.equals(oldLastItem)) {
				throw new AppContextErrorException(String.format("circular dep with %s and %s", newItem, lastItem));
			}
		}
	}

	private List<? extends Class<?>> afterDependencies(List<? extends Class<?>> creationOrder, int clazzToValidateIndex,
	                                                   List<? extends Class<?>> dependencies) {
		return dependencies.stream().filter(dependency -> creationOrder.indexOf(dependency) > clazzToValidateIndex)
				.toList();
	}
}
