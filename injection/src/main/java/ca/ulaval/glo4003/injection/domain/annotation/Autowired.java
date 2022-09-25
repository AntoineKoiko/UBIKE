package ca.ulaval.glo4003.injection.domain.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Specify a method argument to inject Component
 * Can only be used in Component constructor or InjectionFactory methods annotated with Component
 *
 * @see Component
 * @see InjectionFactory
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Autowired {
	String uniqueName();
}
