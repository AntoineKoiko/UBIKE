package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;


import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.docgen.domain.Document;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;

public class ReceiptDocument implements Document {
    private final Idul idul;
    private final Dollar total;

    public ReceiptDocument(Idul idul, Dollar total) {
        this.idul = idul;
        this.total = total;
    }

    @Override
    public String toPrintable() {
        return "--RECEIPT--" +
                "\n" + "For: " + idul.getValue() + "\n" +
                "Total: " + total.toStringCanDollar();
    }
}
