package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;


import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Document;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;

public class AccActivationDocument implements Document {

    private final Idul idul;
    private final TermCode termCode;

    public AccActivationDocument(Idul idul, TermCode termCode) {
        this.idul = idul;
        this.termCode = termCode;
    }

    @Override
    public String toPrintable() {
        return "--ACCOUNT ACTIVATION--" + "\n" +
                "For: " + idul.getValue() + "\n" +
                "Your account was activated for " + termCode.toString() +
                "\n";
    }

}
