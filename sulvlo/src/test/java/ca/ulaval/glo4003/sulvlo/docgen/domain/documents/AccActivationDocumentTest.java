package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermValidationException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AccActivationDocumentTest {

	@Test
	void givenValidIdulAndValidTermCode_whenGetToPrintableFormat_thenGetStringWithIdulAndTermCodeCorrespondingToAccActivation()
			throws AccountException, TermValidationException {
		//given
		Idul idul = new Idul("ANCOU264");
		TermCode termCode = new TermCode("A2023");
		AccActivationDocument accActivationDocument = new AccActivationDocument(idul, termCode);
		//when
		String printableFormat = accActivationDocument.toPrintable();
		//then
		String expectedPrintable = "--ACCOUNT ACTIVATION--" + "\n" +
				"For: " + idul.getValue() + "\n" +
				"Your account was activated for " + termCode.toString() +
				"\n";
		Assertions.assertEquals(expectedPrintable, printableFormat);
	}
}