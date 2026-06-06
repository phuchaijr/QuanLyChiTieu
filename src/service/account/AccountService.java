package service.account;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import model.account.Account;
import model.user.User;
import pattern.AccountFactory;
import repository.AccountRepository;
import service.user.IUserService;

public class AccountService implements IAccountService {
	private Map<String, Account> accountStore = new HashMap<>();
	private IUserService userService;
	private AccountRepository accountRepository;

	public AccountService(IUserService userService) {
		this.userService = userService;
		this.accountRepository = new AccountRepository();
	}

	@Override
	public Account createAccount(String userId, String type, double initBalance, String accountName, String extra1,
			String extra2) {
		User owner = userService.getUserProfile(userId);
		String id = UUID.randomUUID().toString();
		Account acc = AccountFactory.createAccount(type, id, accountName, initBalance, owner, extra1, extra2);
		accountStore.put(id, acc);
		owner.addAccount(acc);
		accountRepository.saveAccount(acc);
		return acc;
	}

	@Override
	public List<Account> getAccountsByUser(String userId) {
		return userService.getUserProfile(userId).getAccounts();
	}

	@Override
	public Account getAccountDetail(String accountId) {
		Account acc = accountStore.get(accountId);
		if (acc != null)
			return acc;
		return accountRepository.findById(accountId);
	}

	@Override
	public void saveAccount(Account account) {
		if (account == null)
			return;
		accountStore.put(account.getId(), account);
		accountRepository.saveAccount(account);
	}
}
