package ca.ulaval.glo4003.exception.service;

import ca.ulaval.glo4003.exception.domain.HandledException;

import java.util.List;

public abstract class BasicErrorExceptionMapperService implements ErrorExceptionMapperService {

    protected final List<HandledException> handledExceptions;

    protected BasicErrorExceptionMapperService(List<HandledException> handledExceptions) {
        this.handledExceptions = handledExceptions;
    }

    @Override
    public HandledExceptionDto mapToHandledException(Exception exception) {
        return handledExceptions.stream()
                .filter(appHandledException -> appHandledException.isApplicableTo(exception))
                .map(appHandledException -> new HandledExceptionDto(appHandledException.getStatus(), exception))
                .findFirst().orElseThrow();
    }

    @Override
    public boolean isSupported(Exception exception) {
        return handledExceptions.stream()
                .anyMatch(appHandledException -> appHandledException.isApplicableTo(exception));
    }
}
