package ca.ulaval.glo4003.locator.domain.clazz.component;


import ca.ulaval.glo4003.locator.domain.clazz.Autowired;
import ca.ulaval.glo4003.locator.domain.clazz.ReflectiveClazz;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TypeComponent extends Component {

	public TypeComponent(Class<?> componentClazz, String name) {
		super(new ReflectiveClazz(componentClazz), name);
	}

	public Object instantiate(Map<Component, Object> dependencies) {
		try {
			Constructor<?> constructor =
					getReflectiveClazz().findConstructorForLoadedObjects(dependencies.values().stream().toList());
			Object[] args = Arrays.stream(constructor.getParameters())
					.map(parameter -> getReflectiveClazz().mapParameterToDependencies(parameter, dependencies))
					.toArray();
			return constructor.newInstance(args);
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
			throw new RuntimeException(
					String.format("No valid constructor for %s using: %s", getName(), dependencies));
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(
					String.format(
							"Could not call any constructor for %s.%n Had %s Object loaded", getName(), dependencies));
		}
	}

	@Override
	public List<Autowired> getAutowires() {
		return Optional.ofNullable(getReflectiveClazz().getParamAnnotatedConstructor(
						ca.ulaval.glo4003.locator.domain.annotation.Autowired.class))
				.map(this::toAutowired)
				.orElseThrow(() -> new RuntimeException(String.format("No Autowired annotation for %s", getName())));
	}

	@Override
	public boolean hasAnnotation(Class<? extends Annotation> annotationClazz) {
		return this.getReflectiveClazz().hasAnnotation(annotationClazz);
	}

	private List<Autowired> toAutowired(Constructor<?> constructor) {
		return Arrays.stream(constructor.getParameters())
				.map(parameter -> new Autowired(parameter.getType(), parameter.getAnnotation(
						ca.ulaval.glo4003.locator.domain.annotation.Autowired.class)))
				.toList();
	}
}
