package ca.ulaval.glo4003.injection.service;

import ca.ulaval.glo4003.injection.domain.Autowired;
import ca.ulaval.glo4003.injection.domain.AutowiredClazz;
import ca.ulaval.glo4003.injection.domain.ComponentClazz;
import ca.ulaval.glo4003.injection.util.ReflectiveUtil;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;

public class AutowiredFinderService {

	public List<AutowiredClazz> findAutowiredClazzs(ComponentClazz aClazz) {
		return ReflectiveUtil.findAnnotatedFields(aClazz.getComponentClazz(), Autowired.class).stream().map(
				Field::getType).map(AutowiredClazz::new).collect(Collectors.toList());
	}
}
