package ca.ulaval.glo4003.docgen.domain.email;

import ca.ulaval.glo4003.docgen.domain.Document;
import ca.ulaval.glo4003.user.domain.Language;

import java.util.List;

public class Email implements Document {
	private final List<Document> documents;

	public Email(List<Document> documents) {
		this.documents = documents;
	}

	@Override
	public String toPrintable(Language language) {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(EmailTraduction.GREETINGS.getFromLanguage(language))
				.append("/n");
		documents.stream().map(document -> document.toPrintable(language))
				.forEachOrdered(printable -> stringBuilder.append(printable).append("/n"));
		return stringBuilder.toString();
	}
}
