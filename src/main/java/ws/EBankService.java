package ws;

import java.util.List;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(serviceName = "Bank")

public class EBankService {
	private double euro = 10.97;
	
	@WebMethod(operationName = "ConvertEuroToDH")
	public double convert(@WebParam(name = "amount") double amount) {		
		return amount * euro;
	}
	
	@WebMethod
	public Account getAccount(@WebParam(name = "id") int id) {
		return new Account(id, 1000 + Math.random()*1000);
	}
	
	@WebMethod
	public List<Account> getAccountList() {
		return List.of(
				new Account(1, 1000 + Math.random()*1000),
				new Account(2, 1000 + Math.random()*1000),
				new Account(3, 1000 + Math.random()*1000)
			);
	}
	
}
