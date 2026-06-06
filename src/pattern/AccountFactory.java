package pattern;
import model.account.Account;
import model.account.BankAccount;
import model.account.CashAccount;
import model.account.EWalletAccount;
import model.user.User;
public class AccountFactory {
	public static Account createAccount(String type, String id, String accountName, double initialBalance, User owner,
			String extra1, String extra2) {
		switch (type.toUpperCase()) {
		case "CASH":
			return new CashAccount(id, accountName, initialBalance, owner);
		case "BANK":
			return new BankAccount(id, accountName, initialBalance, owner, extra1, extra2);
		case "EWALLET":
			return new EWalletAccount(id, accountName, initialBalance, owner, extra1, extra2);
		default:
			throw new IllegalArgumentException("Loại tài khoản không hợp lệ: " + type);
		}
	}
}
