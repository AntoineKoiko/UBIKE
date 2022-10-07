package ca.ulaval.glo4003.term.domain;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.term.infra.TermDto;

@Component(uniqueName = "termFactory")
public class TermFactory {
	public Term createTerm(TermDto termDto) {
		return new Term(FieldValidationUtil.validateDate(termDto.getEnd(), "end"),
				FieldValidationUtil.validateDate(termDto.getStart(), "start"),
				new TermCode(termDto.getCode()));
	}
}
