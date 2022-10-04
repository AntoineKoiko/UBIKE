package ca.ulaval.glo4003.locator.domain.clazz.component;

import ca.ulaval.glo4003.locator.domain.clazz.Autowired;
import ca.ulaval.glo4003.locator.domain.clazz.InjectionFactory;
import ca.ulaval.glo4003.locator.domain.clazz.ReflectiveClazz;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class MethodComponent extends Component {
	private final InjectionFactory injectionFactory;
	private final Method method;

	public MethodComponent(Class<?> componentClazz, InjectionFactory injectionFactory, String name,
	                       Method method) {
		super(new ReflectiveClazz(componentClazz), name);
		this.method = method;
		this.injectionFactory = injectionFactory;
	}

	public Object instantiate(Map<Component, Object> dependencies) {
		try {
			Object[] args = Arrays.stream(method.getParameters())
					.map(parameter -> getReflectiveClazz().mapParameterToDependencies(parameter, dependencies))
					.toArray();
			return method.invoke(injectionFactory.getFactoryInstance(), args);
		} catch (NoSuchMethodException e) {
			e.printStackTrace();
			throw new RuntimeException(
					String.format("No valid method for %s using: %s", getName(),
							dependencies));
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(
					String.format(
							"Could not call any method for %s. %n Had %s Object loaded",
							getName(), dependencies));
		}
	}

	@Override
	public List<Autowired> getAutowires() {
		return injectionFactory.autowiredArgsForMethod(method);
	}

	@Override
	public boolean hasAnnotation(Class<? extends Annotation> annotationClazz) {
		return method.isAnnotationPresent(annotationClazz);
	}
}
