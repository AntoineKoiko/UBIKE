package ca.ulaval.glo4003.sulvlo.pass.api;

public class PassStatusResponse {
    private Boolean isValid;
    private String passNumber;

    public Boolean getValid() {
        return isValid;
    }

    public void setValid(Boolean valid) {
        isValid = valid;
    }

    public String getPassNumber() {
        return passNumber;
    }

    public void setPassNumber(String passNumber) {
        this.passNumber = passNumber;
    }
}
