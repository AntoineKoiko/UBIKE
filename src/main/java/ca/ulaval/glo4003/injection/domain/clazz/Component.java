package ca.ulaval.glo4003.injection.domain.clazz;

import ca.ulaval.glo4003.exception.domain.AppContextErrorException;
import ca.ulaval.glo4003.injection.domain.type.ReflectiveClazz;
import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;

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

	public abstract Object instantiate(Map<Component, Object> dependencies) throws AppContextErrorException;

	public boolean canUse(Component component) {
		if (getAutowires().isEmpty()) {
			return false;
		} else {
			return getAutowires().stream().anyMatch(autowired -> autowired.canBe(component));
		}
	}

	public abstract List<Autowired> getAutowires();

	public String getName() {
		return name;
	}

	public boolean sameName(String otherName) {
		return Optional.ofNullable(name).filter(val -> !otherName.isBlank()).filter(val -> val.equals(otherName))
				.isPresent();
	}

	@Override
	public int hashCode() {
		return new HashCodeBuilder(17, 37).append(reflectiveClazz.getClazz()).append(name).toHashCode();
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (o == null || getClass() != o.getClass()) {
			return false;
		}
		final Component component = (Component) o;
		return new EqualsBuilder().append(reflectiveClazz.getClazz(), component.getReflectiveClazz().getClazz())
				.append(name, component.name).isEquals();
	}

	public ReflectiveClazz getReflectiveClazz() {
		return reflectiveClazz;
	}
}
