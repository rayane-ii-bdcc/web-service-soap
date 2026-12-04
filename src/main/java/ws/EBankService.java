package ws;

import java.util.List;

public class EBankService {
	private double euro = 10.97;
	
	public double convert(double amount) {		
		return amount * euro;
	}
	
	public Account getAccount(int id) {
		return new Account(id, 1000 + Math.random()*1000);
	}
	
	public List<Account> getAccountList() {
		return List.of(
				new Account(1, 1000 + Math.random()*1000),
				new Account(2, 1000 + Math.random()*1000),
				new Account(3, 1000 + Math.random()*1000)
			);
	}
	
}
