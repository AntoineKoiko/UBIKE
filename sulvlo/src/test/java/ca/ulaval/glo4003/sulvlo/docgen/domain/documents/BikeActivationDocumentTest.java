package ca.ulaval.glo4003.sulvlo.docgen.domain.documents;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountException;
import ca.ulaval.glo4003.sulvlo.account.domain.identification.Idul;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class BikeActivationDocumentTest {

	@Test
	void givenValidIdualAndValidTokenNumber_whenGetToPrintableFormat_thenGetStringWithIdulAndTokenNumberCorrespondingToBikeActivation()
			throws AccountException {

		//given
		Idul idul = new Idul("ANCOU264");
		String tokenNumber = "1234";
		BikeActivationDocument bikeActivationDocument = new BikeActivationDocument(idul, tokenNumber);
		//when
		String printableFormat = bikeActivationDocument.toPrintable();
		//then
		String expectedPrintable = "--BIKE ACTIVATION--" + "\n" +
				"For: " + idul.getValue() + "\n" +
				"TOKEN_NUMBER: " + tokenNumber;
		Assertions.assertEquals(expectedPrintable, printableFormat);
	}
}