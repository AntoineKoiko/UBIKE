package ca.ulaval.glo4003.injection.domain.clazz;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import java.lang.annotation.ElementType;
import java.lang.reflect.Field;
import java.util.*;

public class Component {

	private final Class<?> componentClazz;
	private final Class<?> instantiatingClazz;
	private final List<Autowired> autowires;
	private final ElementType elementType;
	private final String uniqueName;

	public Component(Class<?> componentClazz, ElementType elementType, String uniqueName) {
		this.componentClazz = componentClazz;
		this.instantiatingClazz = componentClazz;
		if (elementType.equals(ElementType.METHOD)) {
			throw new RuntimeException("Cannot have a component on method with no pre-defined Autowired");
		}
		this.autowires = autowiresFromFields();
		this.elementType = elementType;
		this.uniqueName = generateUniqueName(componentClazz, uniqueName);
	}

	private List<Autowired> autowiresFromFields() {
		Set<Field> annotatedFields = new HashSet<>();
		Class<?> currClazz = componentClazz;
		while (currClazz != null) {
			annotatedFields.addAll(Arrays.stream(currClazz.getDeclaredFields())
					.filter(field -> field.isAnnotationPresent(
							ca.ulaval.glo4003.injection.domain.annotation.Autowired.class))
					.toList());
			currClazz = currClazz.getSuperclass();
		}
		return annotatedFields.stream()
				.map(field -> new Autowired(field.getType(), field.getAnnotation(
						ca.ulaval.glo4003.injection.domain.annotation.Autowired.class).uniqueName()))
				.toList();
	}

	private String generateUniqueName(Class<?> componentClazz, String uniqueName) {
		return Optional.ofNullable(uniqueName).filter(val -> !val.isBlank()).orElse(componentClazz.getName());
	}

	public Component(Class<?> componentClazz, List<Autowired> autowires, Class<?> factoryClazz,
	                 String uniqueName) {
		this.componentClazz = componentClazz;
		this.instantiatingClazz = factoryClazz;
		this.autowires = autowires;
		this.elementType = ElementType.METHOD;
		this.uniqueName = generateUniqueName(componentClazz, uniqueName);
	}

	public Class<?> getComponentClazz() {
		return componentClazz;
	}

	public boolean implement(Class<?> clazz) {
		return clazz.isAssignableFrom(this.componentClazz);
	}

	public boolean canUse(Component component) {
		if (autowires.isEmpty()) {
			return false;
		} else {
			return autowires.stream().anyMatch(autowired -> autowired.canBe(component));
		}
	}

	public List<Autowired> getAutowires() {
		return this.autowires;
	}

	public Class<?> getInstantiatingClazz() {
		return instantiatingClazz;
	}

	public boolean usingFactory() {
		return elementType.equals(ElementType.METHOD);
	}

	public boolean usingConstructor() {
		return elementType.equals(ElementType.TYPE);
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(uniqueName).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		final Component that = (Component) o;

		return new EqualsBuilder().append(uniqueName, that.uniqueName).isEquals();
	}

	public String getUniqueName() {
		return uniqueName;
	}
}
