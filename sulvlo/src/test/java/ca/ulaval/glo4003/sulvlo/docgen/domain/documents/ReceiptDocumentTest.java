package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;

import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.Dollar;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReceiptDocumentTest {

    @Test
    void givenValidIdulAndValidTotal_whenNewInstance_thenGetInstanciatedReceiptDocument() {
        //given
        Idul idul = new Idul("ANCOU264");
        Dollar total = new Dollar(42.0f);
        //when
        ReceiptDocument receiptDocument = new ReceiptDocument(idul, total);
        //then
        Assertions.assertNotNull(receiptDocument);
        Assertions.assertEquals(ReceiptDocument.class, receiptDocument.getClass());
    }

    @Test
    void givenValidIdulAndValidTotal_whenGetToPrintableFormat_thenGetStringWithIdulAndTotalCorrespondingToReceipt() {
        //given
        Idul idul = new Idul("ANCOU264");
        Dollar total = new Dollar(42.0f);
        ReceiptDocument receiptDocument = new ReceiptDocument(idul, total);
        //when
        String printableFormat = receiptDocument.toPrintable();
        //then
        String expectedPrintable = "--RECEIPT--" +
                "\n" + "For: " + idul.getValue() + "\n" +
                "Total: " + total.toStringCanDollar();
        Assertions.assertEquals(expectedPrintable, printableFormat);
    }

}