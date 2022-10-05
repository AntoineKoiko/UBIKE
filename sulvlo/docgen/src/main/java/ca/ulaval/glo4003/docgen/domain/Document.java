package ca.ulaval.glo4003.docgen.domain;

import ca.ulaval.glo4003.user.domain.Language;

public interface Document {
	String toPrintable(Language language);
}
