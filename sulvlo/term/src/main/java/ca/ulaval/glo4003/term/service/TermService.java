package ca.ulaval.glo4003.term.service;

import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.term.domain.Term;
import ca.ulaval.glo4003.term.domain.TermCode;
import ca.ulaval.glo4003.term.domain.TermRepository;

import java.security.InvalidParameterException;
import java.util.Optional;

@Component(uniqueName = "termService")
public class TermService {
	private final TermRepository termRepository;

	public TermService(@Autowired(uniqueName = "termRepository") TermRepository termRepository) {
		this.termRepository = termRepository;
	}

	public Term fetchSession(TermCode termCode) {
		//TODO: find all session code for exception message
		return Optional.ofNullable(termRepository.findSessionBySessionCode(termCode))
				.orElseThrow(() -> new InvalidParameterException("This session is not available for sale"));
	}
}
