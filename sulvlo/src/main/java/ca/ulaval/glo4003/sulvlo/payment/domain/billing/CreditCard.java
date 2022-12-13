package ca.ulaval.glo4003.sulvlo.payment.domain.billing;

import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;

import java.security.InvalidParameterException;
import java.time.YearMonth;
import java.util.regex.Pattern;

public class CreditCard {

    private static final Pattern visaValidator = Pattern.compile("^4[0-9]{12}(?:[0-9]{3})?$");
    private static final Pattern visaMastercardValidator =
            Pattern.compile("^(?:4[0-9]{12}(?:[0-9]{3})?|5[1-5][0-9]{14})$");
    private static final Pattern mastercardValidator = Pattern.compile(
            "^(5[1-5][0-9]{14}|2(22[1-9][0-9]{12}|2[3-9][0-9]{13}|[3-6][0-9]{14}|7[0-1][0-9]{13}|720[0-9]{12}))$");
    private static final Pattern cvcValidator = Pattern.compile("^[0-9]{3}$");
    private final String cardNumber;
    private final String cardCvc;
    private final YearMonth cardExpiration;

    public CreditCard(String cardNumber, String cardCvc, YearMonth cardExpiration) {
        validateCardNumber(cardNumber);
        this.cardNumber = cardNumber;
        validateCvc(cardCvc);
        this.cardCvc = cardCvc;
        this.cardExpiration = cardExpiration;
    }

    private void validateCardNumber(String cardNumber) {
        if (!mastercardValidator.matcher(cardNumber).matches() &&
                !visaValidator.matcher(cardNumber).matches() &&
                !visaMastercardValidator.matcher(cardNumber).matches()
        ) {
            throw new InvalidCreditCardException(
                    "Invalid credit card, only visa or mastercard are accepted");
        }
    }

    private void validateCvc(String cvc) {
        if (!cvcValidator.matcher(cvc).matches()) {
            throw new InvalidParameterException("Invalid cvc: should contain only 3 digits");
        }
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardCvc() {
        return cardCvc;
    }

    public YearMonth getCardExpiration() {
        return cardExpiration;
    }

    public String getLastCardNumber() {
        return String.format("****-****-****-%s", cardNumber.substring(cardNumber.length() - 4));
    }
}
