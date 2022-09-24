package ca.ulaval.glo4003.injection.domain;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

import java.util.Set;

public class AutowiredClazz {
	private Class<?> autowired;

	public AutowiredClazz(Class<?> autowired) {
		this.autowired = autowired;
	}

	public ComponentClazz toComponents(Set<ComponentClazz> componentClazzes) {
		return componentClazzes.stream().filter(componentClazz -> componentClazz.implement(autowired)).findFirst()
				.orElse(null);
	}

	public Class<?> getAutowired() {
		return autowired;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		final AutowiredClazz that = (AutowiredClazz) o;

		return new EqualsBuilder().append(autowired, that.autowired).isEquals();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(autowired).toHashCode();
	}
}
