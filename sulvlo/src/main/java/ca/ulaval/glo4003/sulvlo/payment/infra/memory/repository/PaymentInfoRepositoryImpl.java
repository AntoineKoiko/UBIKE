package ca.ulaval.glo4003.sulvlo.payment.infra.memory.repository;

import ca.ulaval.glo4003.sulvlo.account.domain.AccountId;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfo;
import ca.ulaval.glo4003.sulvlo.payment.domain.billing.PaymentInfoRepository;
import ca.ulaval.glo4003.sulvlo.payment.domain.exception.InvalidCreditCardException;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoDtoDao;
import ca.ulaval.glo4003.sulvlo.payment.infra.PaymentInfoInfraDto;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.assembler.PaymentInfoMemoryAssembler;
import ca.ulaval.glo4003.sulvlo.payment.infra.memory.factory.PaymentInfoMemoryFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentInfoRepositoryImpl implements PaymentInfoRepository {

	private final PaymentInfoDtoDao paymentInfoDtoDao;
	private final PaymentInfoMemoryAssembler paymentInfoMemoryAssembler;
	private final PaymentInfoMemoryFactory paymentInfoMemoryFactory;

	public PaymentInfoRepositoryImpl(PaymentInfoDtoDao paymentInfoDtoDao,
	                                 PaymentInfoMemoryAssembler paymentInfoMemoryAssembler,
	                                 PaymentInfoMemoryFactory paymentInfoMemoryFactory) {
		this.paymentInfoDtoDao = paymentInfoDtoDao;
		this.paymentInfoMemoryAssembler = paymentInfoMemoryAssembler;
		this.paymentInfoMemoryFactory = paymentInfoMemoryFactory;
	}

	@Override
	public void save(PaymentInfo paymentInfo, AccountId accountId) {
		paymentInfoDtoDao.save(paymentInfoMemoryAssembler.toDto(accountId, paymentInfo));
	}

	@Override
	public List<PaymentInfo> findPaymentInfo(AccountId accountId) throws InvalidCreditCardException {
		List<PaymentInfo> list = new ArrayList<>();
		for (PaymentInfoInfraDto paymentInfoInfraDto : paymentInfoDtoDao.findPaymentInfoDto(accountId.getUniqueId())) {
			PaymentInfo paymentInfo = paymentInfoMemoryFactory.createPaymentInfo(paymentInfoInfraDto);
			list.add(paymentInfo);
		}
		return list;
	}

	@Override
	public Optional<PaymentInfo> findPaymentInfo(String paymentInfoNumber, AccountId accountId)
			throws InvalidCreditCardException {
		Optional<PaymentInfoInfraDto> paymentInfoDto =
				paymentInfoDtoDao.findPaymentInfoDto(paymentInfoNumber, accountId.getUniqueId());
		if (paymentInfoDto.isPresent()) {
			return Optional.ofNullable(paymentInfoMemoryFactory.createPaymentInfo(paymentInfoDto.get()));
		}
		return Optional.empty();
	}
}
