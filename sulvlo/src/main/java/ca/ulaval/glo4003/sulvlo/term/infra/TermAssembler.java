package ca.ulaval.glo4003.sulvlo.term.infra;

import ca.ulaval.glo4003.common.domain.util.FieldValidationUtil;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;

@Component(uniqueName = "termAssembler")
public class TermAssembler {
	public Term toTerm(TermDto termDto) {
		return new Term(FieldValidationUtil.validateDate(termDto.getEnd(), "end"),
				FieldValidationUtil.validateDate(termDto.getStart(), "start"),
				new TermCode(termDto.getCode()));
	}
}
