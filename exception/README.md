# What is does

It catches all exceptions made by your jetty API then returns a ErrorExceptionResponse.class as JSON.
Use impl of ErrorExceptionMapperService.class to defined handled exceptions.

# How to use

- Define implementations for ErrorExceptionMapperService.class
- create an instance for ErrorExceptionMapper.class
- add ExceptionResourceConfig.class to your org.glassfish.jersey.server.ResourceConfig

### exemple with injection module

- injection module

```
<groupId>ca.ulaval.glo4003</groupId>
<artifactId>injection</artifactId>
```

- exemple

```
@Component(uniqueName = "appErrorExceptionMapperService")
public class AppErrorExceptionMapperService implements ErrorExceptionMapperService {
private static final List<HandledException> appHandledExceptions =
List.of(new HandledException(InvalidParameterException.class, 422));

	@Override
	public HandledExceptionDto mapToHandledException(Exception exception) {
		return appHandledExceptions.stream()
				.filter(appHandledException -> appHandledException.isApplicableTo(exception))
				.map(appHandledException -> new HandledExceptionDto(appHandledException.getStatus(), exception))
				.findFirst().orElseThrow();
	}

	@Override
	public boolean isSupported(Exception exception) {
		return appHandledExceptions.stream()
				.anyMatch(appHandledException -> appHandledException.isApplicableTo(exception));
	}
}
```