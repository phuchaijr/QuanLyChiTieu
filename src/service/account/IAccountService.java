package service.account;

import java.util.List;
import model.account.Account;

public interface IAccountService {
	Account createAccount(String userId, String type, double initBalance, String accountName, String extra1,
			String extra2);

	List<Account> getAccountsByUser(String userId);

	Account getAccountDetail(String accountId);

	void saveAccount(Account account);
}
