package ca.ulaval.glo4003.sulvlo.payment.domain.exception;

public class NoPaymentInfoFound extends RuntimeException {
    public NoPaymentInfoFound(String message) {
        super(message);
    }
}
