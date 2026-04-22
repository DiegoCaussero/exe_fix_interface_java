package application;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import model.entities.Contract;
import model.entities.Installment;
import model.services.ContractService;
import model.services.PaypalService;

public class Program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("Entre com os dados do contrado: ");
		System.out.print("Numero: ");
		int nun = sc.nextInt();
		System.out.print("Data (dd/MM/yyyy): ");
		sc.nextLine();
		LocalDate contractDate = LocalDate.parse(sc.nextLine(), fmt);
		System.out.print("Valor do contrato: ");
		double contractTotalValue = sc.nextDouble();
		System.out.print("Entre com o numero de parcelas: ");
		int nParcelas = sc.nextInt();
		
		Contract contract = new Contract(nun, contractDate, contractTotalValue);
		ContractService service = new ContractService(new PaypalService());
		service.processContract(contract, nParcelas);
		
		System.out.println("Parcelas: ");
		for (Installment parcelas : contract.getInstallments()) {
			System.out.println(parcelas);
		}
		
		sc.close();
	}

}
