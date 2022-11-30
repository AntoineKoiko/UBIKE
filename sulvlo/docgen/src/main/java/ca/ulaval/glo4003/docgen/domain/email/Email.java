package ca.ulaval.glo4003.docgen.domain.email;

import ca.ulaval.glo4003.docgen.domain.Document;

import java.util.List;

public class Email implements Document {
	static private final String greetings = "Bonjour";
	private final List<Document> documents;

	public Email(List<Document> documents) {
		this.documents = documents;
	}

	@Override
	public String toPrintable() {
		StringBuilder stringBuilder = new StringBuilder();
		stringBuilder.append(greetings)
				.append("\n");
		documents.stream().map(Document::toPrintable)
				.forEachOrdered(printable -> stringBuilder.append(printable).append("\n"));
		return stringBuilder.toString();
	}
}
