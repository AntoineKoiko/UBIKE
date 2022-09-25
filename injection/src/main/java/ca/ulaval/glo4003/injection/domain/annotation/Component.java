package ca.ulaval.glo4003.injection.domain.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Specify a class or method that need to be loaded using other Components by Autowired.
 * <p>
 * To load via constructor, add it to Type then add Autowired to constructor params
 * <p>
 * To load via method, add it to method then make sure the Type is InjectionFactory
 *
 * @see Autowired
 * @see InjectionFactory
 */
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD})
public @interface Component {
	String uniqueName();
}
