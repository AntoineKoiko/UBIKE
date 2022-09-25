package ca.ulaval.glo4003.injection.domain.clazz;

import com.google.common.reflect.ClassPath;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class PackageClazzes {
	private final List<Class<?>> foundClazzes;

	public PackageClazzes(String rootPkgName) throws IOException {
		foundClazzes = ClassPath.from(ClassLoader.getSystemClassLoader())
				.getAllClasses()
				.stream()
				.filter(classInfo -> classInfo.getPackageName().startsWith(rootPkgName))
				.map(ClassPath.ClassInfo::load)
				.collect(Collectors.toList());
	}

	public List<Class<?>> findAnnotatedClazzes(Class<? extends Annotation> annotation) {
		return foundClazzes.stream()
				.filter(clazz -> Objects.nonNull(clazz.getAnnotation(annotation)))
				.toList();
	}
}
