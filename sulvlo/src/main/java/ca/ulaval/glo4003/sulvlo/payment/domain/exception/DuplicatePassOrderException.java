package ca.ulaval.glo4003.sulvlo.payment.domain.exception;

public class DuplicatePassOrderException extends RuntimeException {
    public DuplicatePassOrderException(String message) {
        super(message);
    }
}
