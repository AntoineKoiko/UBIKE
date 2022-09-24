package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.AutowiredClazz;
import ca.ulaval.glo4003.injection.domain.Component;
import ca.ulaval.glo4003.injection.domain.ComponentClazz;
import ca.ulaval.glo4003.injection.domain.SingletonInjectionContext;
import com.google.common.reflect.ClassPath;

import java.io.IOException;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ComponentFinderService {
	private final AutowiredFinderService autowiredFinderService;

	public ComponentFinderService(AutowiredFinderService autowiredFinderService) {
		this.autowiredFinderService = autowiredFinderService;
	}

	public SingletonInjectionContext findComponentInstances(String rootPkgName) throws AppContextErrorException {
		try {
			List<ComponentClazz> components = ClassPath.from(ClassLoader.getSystemClassLoader())
					.getAllClasses()
					.stream()
					.filter(classInfo -> classInfo.getPackageName().contains(rootPkgName))
					.map(ClassPath.ClassInfo::load)
					.filter(clazz -> Objects.nonNull(clazz.getAnnotation(Component.class)))
					.map(ComponentClazz::new)
					.collect(Collectors.toList());
			Map<ComponentClazz, List<AutowiredClazz>> collect = components
					.stream()
					.collect(Collectors.toMap(Function.identity(), autowiredFinderService::findAutowiredClazzs));
			return new SingletonInjectionContext(collect);
		} catch (IOException e) {
			throw new AppContextErrorException(String.format("Could not find classes in package %s", rootPkgName));
		}
	}
}
