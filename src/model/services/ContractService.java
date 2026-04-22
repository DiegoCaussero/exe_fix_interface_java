package model.services;

import java.time.LocalDate;

import model.entities.Contract;
import model.entities.Installment;

public class ContractService {
	
	private OnlinePaymentService onlinePaymentService;
	
	public ContractService(OnlinePaymentService onlinePaymentService) {
		this.onlinePaymentService = onlinePaymentService;
	}

	public void processContract(Contract contract, Integer months) {
		double basicParc = contract.getTotalValue() / months;
		for (int cc = 1; cc <= months; cc++) {
			LocalDate parcDate = contract.getDate().plusMonths(cc);
			double juros = onlinePaymentService.interest(basicParc, cc);
			double tax = onlinePaymentService.paymentFee(basicParc + juros);
			double parcFinal = basicParc + juros + tax;
			contract.getInstallments().add(new Installment(parcDate, parcFinal));	
		}	
	}
	
}
