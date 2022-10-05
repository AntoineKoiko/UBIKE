package ca.ulaval.glo4003.locator.domain.clazz.component;

import ca.ulaval.glo4003.locator.domain.clazz.Autowired;
import ca.ulaval.glo4003.locator.domain.clazz.ReflectiveClazz;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class Component {

	private final ReflectiveClazz reflectiveClazz;
	private final String name;

	protected Component(ReflectiveClazz reflectiveClazz, String name) {
		this.reflectiveClazz = reflectiveClazz;
		this.name = name;
	}

	public boolean implement(Class<?> clazz) {
		return clazz.isAssignableFrom(this.reflectiveClazz.getClazz());
	}

	public abstract Object instantiate(Map<Component, Object> dependencies);

	public boolean canUse(Component component) {
		if (getAutowires().isEmpty()) {
			return false;
		} else {
			return getAutowires().stream().anyMatch(autowired -> autowired.canBe(component));
		}
	}

	public abstract List<Autowired> getAutowires();

	public boolean sameName(String otherName) {
		return Optional.ofNullable(name).filter(val -> !otherName.isBlank()).filter(val -> val.equals(otherName))
				.isPresent();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(name).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Component component = (Component) o;
		return new EqualsBuilder().append(name, component.name).isEquals();
	}

	public ReflectiveClazz getReflectiveClazz() {
		return reflectiveClazz;
	}

	public String getName() {
		return name;
	}

	public abstract boolean hasAnnotation(Class<? extends Annotation> annotationClazz);
}
