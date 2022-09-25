package ca.ulaval.glo4003.injection.domain.clazz;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.type.ReflectiveClazz;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class TypeComponent extends Component {

	public TypeComponent(Class<?> componentClazz, String name) {
		super(new ReflectiveClazz(componentClazz), name);
	}

	public Object instantiate(Map<Component, Object> dependencies)
			throws AppContextErrorException {
		try {
			Constructor<?> constructor =
					getReflectiveClazz().findConstructorForLoadedObjects(dependencies.values().stream().toList());
			Object[] objects = Arrays.stream(constructor.getParameters())
					.map(parameter -> getReflectiveClazz().mapParameterToDependencies(parameter, dependencies))
					.toArray();
			return constructor.newInstance(objects);
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format("No valid constructor for %s using: %s", getName(), dependencies));
		} catch (Exception e) {
			e.printStackTrace();
			throw new AppContextErrorException(
					String.format(
							"Could not call any constructor for %s.%n Had %s Object loaded", getName(), dependencies));
		}
	}

	@Override
	public List<Autowired> getAutowires() {
		return Optional.ofNullable(getReflectiveClazz().getParamAnnotatedConstructor(
						ca.ulaval.glo4003.injection.domain.annotation.Autowired.class))
				.map(this::toAutowired)
				.orElseThrow(() -> new RuntimeException(String.format("No Autowired annotation for %s", getName())));
	}

	private List<Autowired> toAutowired(Constructor<?> constructor) {
		return Arrays.stream(constructor.getParameters())
				.map(parameter -> new Autowired(parameter.getType(),
						parameter.getAnnotation(ca.ulaval.glo4003.injection.domain.annotation.Autowired.class)
								.uniqueName())).toList();
	}
}
