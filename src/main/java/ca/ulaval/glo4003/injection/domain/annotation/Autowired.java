package ca.ulaval.glo4003.injection.domain.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Specify a field that must be set with Component
 * Specify a method argument to inject Component
 *
 * @see Component
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
public @interface Autowired {
	String uniqueName() default "";
}
