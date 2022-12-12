package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;


import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Document;

public class BikeActivationDocument implements Document {
    private final Idul idul;
    private final String tokenNumber;

    public BikeActivationDocument(Idul idul, String tokenNumber) {
        this.idul = idul;
        this.tokenNumber = tokenNumber;
    }

    @Override
    public String toPrintable() {
        return "--BIKE ACTIVATION--" + "\n" +
                "For: " + idul.getValue() + "\n" +
                "TOKEN_NUMBER: " + tokenNumber;
    }
}
