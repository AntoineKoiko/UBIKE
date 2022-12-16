package ca.ulaval.glo4003.sulvlo.payment.api.assembler;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.sulvlo.pass.domain.BasicPassOrderDto;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.BillingType;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.Frequency;
import ca.ulaval.glo4003.sulvlo.pass.domain.params.PassTimeDuration;
import ca.ulaval.glo4003.sulvlo.payment.api.request.OrderPaymentRequest;
import ca.ulaval.glo4003.sulvlo.payment.api.request.PassCreationRequest;
import ca.ulaval.glo4003.sulvlo.payment.service.dto.PaymentDto;
import ca.ulaval.glo4003.sulvlo.term.domain.RegisteredTerms;
import ca.ulaval.glo4003.sulvlo.term.domain.Term;
import ca.ulaval.glo4003.sulvlo.term.domain.TermCode;
import ca.ulaval.glo4003.sulvlo.term.domain.TermValidationException;

@Component(uniqueName = "orderAssembler")
public class OrderAssembler {
	private final RegisteredTerms registeredTerms;

	public OrderAssembler(@Autowired(uniqueName = "registeredTerms") RegisteredTerms registeredTerms) {
		this.registeredTerms = registeredTerms;
	}

	public BasicPassOrderDto toDto(PassCreationRequest buyableItemRequest) throws TermValidationException {
		Term term = registeredTerms.fetchTerm(new TermCode(buyableItemRequest.getTerm()));

		Frequency frequency = buyableItemRequest.getFrequency();
		BillingType billingType = buyableItemRequest.getBillingType();
		PassTimeDuration passTimeDuration = buyableItemRequest.getPassTimeDuration();

		return new BasicPassOrderDto(term, passTimeDuration, frequency, billingType);
	}

	public PaymentDto toDto(OrderPaymentRequest orderPaymentRequest) {
		return new PaymentDto(orderPaymentRequest.getPaymentInfoNumber());
	}
}
