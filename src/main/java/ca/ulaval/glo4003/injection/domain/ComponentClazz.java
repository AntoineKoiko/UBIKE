package ca.ulaval.glo4003.injection.domain;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

public class ComponentClazz {

	private Class<?> componentClazz;

	public ComponentClazz(Class<?> componentClazz) {
		this.componentClazz = componentClazz;
	}

	public boolean implement(Class<?> autowired) {
		return autowired.isAssignableFrom(this.componentClazz);

	}

	public Class<?> getComponentClazz() {
		return componentClazz;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}

		if (o == null || getClass() != o.getClass()) {
			return false;
		}

		final ComponentClazz that = (ComponentClazz) o;

		return new EqualsBuilder().append(componentClazz, that.componentClazz).isEquals();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(componentClazz).toHashCode();
	}

	public String getName() {
		return this.getComponentClazz().getName();
	}
}
