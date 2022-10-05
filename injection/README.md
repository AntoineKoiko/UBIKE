# What is does

It add Instances created with @Component into InjectionServiceLocator.class using InjectionServiceLocatorFactory.class.

# How to use

- Add annotations
- use InjectionServiceLocator.class

### Add annotations exemples

- Type defined @Component

```
@Component(uniqueName = "barr")
public class AnyClassWithNoDependency {
}

injectionServiceLocator.loadDependencies();
AnyClassWithNoDependency anyClassWithNoDependency = injectionServiceLocator
                                                .dependencyFor(AnyClassWithNoDependency.class)
```

```
@Component(uniqueName = "foo")
public class AnyClassWithDependency {
    private final AnyClassWithNoDependency dependency;
    public AnyClassWithDepency(@Autowired(uniqueName = "barr")AnyClassWithNoDependency dependency){
        this.dependency = dependency;
    }
}

injectionServiceLocator.loadDependencies();
AnyClassWithDependency anyClassWithDependency = injectionServiceLocator
                                                .dependencyFor(AnyClassWithDependency.class)
```

- Method defined @Component

```
@InjectionFactory
public class InjectionFactoryInstance {
    @Component(uniqueName = "injectionFactoryBarr")
    public AnyClassWithNoDependency createAnyClassWithNoDependency(){
        return new AnyClassWithNoDependency();
    }

    @Component(uniqueName = "injectionFactoryBarr")
    public AnyClassWithDependency createAnyClassWithDependency(@Autowired(uniqueName = "injectionFactoryBarr")AnyClassWithNoDependency dependency){
        return new AnyClassWithDependency(dependency)
    }
}

injectionServiceLocator.loadDependencies();
AnyClassWithDependency anyClassWithDependency = injectionServiceLocator
                                                .dependencyFor(AnyClassWithDependency.class)
```

### Use InjectionServiceLocator.class

- create a InjectionServiceLocator.class

```
CallBackChecker callBackChecker = new CallBackChecker();
DependencySorterImpl dependencySorter = new DependencySorterImpl(callBackChecker);
List<ComponentFinderTemplate> componentFinderTemplates = Arrays.asList(new ComponentConstructorFinder(),
				new ComponentInjectionFactoryFinder());
InjectionServiceLocator injectionServiceLocator = new InjectionServiceLocatorFactory(componentFinderTemplates)
                                                        .extractInjectionContext("java.com", dependencySorter);
```

- setup InjectionServiceLocator.class

```
injectionServiceLocator.loadDependencies(); //only needed 1 time

```

- find Component for AnyClazz.java

```
injectionServiceLocator.dependencyFor(AnyClazz.class)
```