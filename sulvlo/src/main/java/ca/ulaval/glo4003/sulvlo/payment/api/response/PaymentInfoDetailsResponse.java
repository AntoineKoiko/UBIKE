package ca.ulaval.glo4003.sulvlo.payment.api.response;

public class PaymentInfoDetailsResponse {
    private String paymentInfoNumber;
    private String lastCardNumber;

    public String getPaymentInfoNumber() {
        return paymentInfoNumber;
    }

    public void setPaymentInfoNumber(String paymentInfoNumber) {
        this.paymentInfoNumber = paymentInfoNumber;
    }

    public String getLastCardNumber() {
        return lastCardNumber;
    }

    public void setLastCardNumber(String lastCardNumber) {
        this.lastCardNumber = lastCardNumber;
    }
}
