package ca.ulaval.glo4003.sulvlo.payment.api.request;

public class PassCreationRequest {
    private String term;
    private String passTimeDuration;
    private String frequency;
    private String billingType;

    public String getPassTimeDuration() {
        return passTimeDuration;
    }

    public void setPassTimeDuration(String passTimeDuration) {
        this.passTimeDuration = passTimeDuration;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public String getBillingType() {
        return billingType;
    }

    public void setBillingType(String billingType) {
        this.billingType = billingType;
    }
}
