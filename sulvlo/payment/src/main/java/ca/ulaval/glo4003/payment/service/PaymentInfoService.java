package ca.ulaval.glo4003.payment.service;


import ca.ulaval.glo4003.locator.domain.annotation.Autowired;
import ca.ulaval.glo4003.locator.domain.annotation.Component;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfo;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfoFactory;
import ca.ulaval.glo4003.payment.domain.info.PaymentInfoRepository;
import ca.ulaval.glo4003.payment.service.dto.CreditCardDto;
import ca.ulaval.glo4003.user.domain.Idul;
import ca.ulaval.glo4003.user.domain.User;
import ca.ulaval.glo4003.user.service.UserService;

import java.security.InvalidParameterException;
import java.util.List;
import java.util.Optional;

@Component(uniqueName = "paymentInfoService")
public class PaymentInfoService {
	private final PaymentInfoRepository paymentInfoRepository;
	private final UserService userService;
	private final PaymentInfoFactory paymentInfoFactory;

	public PaymentInfoService(
			@Autowired(uniqueName = "paymentInfoRepository") PaymentInfoRepository paymentInfoRepository,
			@Autowired(uniqueName = "userService") UserService userService,
			@Autowired(uniqueName = "paymentInfoFactory") PaymentInfoFactory paymentInfoFactory
	) {
		this.paymentInfoRepository = paymentInfoRepository;
		this.userService = userService;
		this.paymentInfoFactory = paymentInfoFactory;
	}

	public PaymentInfo addPaymentInfo(Idul idul, CreditCardDto creditCardDto) {
		User user = userService.findUserByIdul(idul);
		PaymentInfo paymentInfo = paymentInfoFactory.createCreditCardPaymentInfo(user, creditCardDto);
		this.paymentInfoRepository.save(paymentInfo);
		return paymentInfo;
	}

	public PaymentInfo fetchPaymentInfo(String paymentInfoNumber) {
		return Optional.ofNullable(paymentInfoRepository.findByPaymentInfoNumber(paymentInfoNumber)).orElseThrow(
				() -> new InvalidParameterException(
						String.format("The payment info %s doesnt exist", paymentInfoNumber)));
	}

	public List<PaymentInfo> fetchAllPaymentInfo(Idul idul) {
		User user = userService.findUserByIdul(idul);
		return paymentInfoRepository.findByUser(user);
	}

	public PaymentInfo fetchDefaultPaymentInfo(User userOwner) {
		return paymentInfoRepository.findByUser(userOwner).stream().findAny()
				.orElseThrow(); //todo ajouter la notion de default payment
	}
}
