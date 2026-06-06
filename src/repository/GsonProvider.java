package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.account.Account;
import model.account.BankAccount;
import model.account.CashAccount;
import model.account.EWalletAccount;

public class GsonProvider {
    private static final Gson gson = createGson();

    private static Gson createGson() {
        RuntimeTypeAdapterFactory<Account> accountFactory = RuntimeTypeAdapterFactory
                .of(Account.class, "__type")
                .registerSubtype(BankAccount.class, "BankAccount")
                .registerSubtype(CashAccount.class, "CashAccount")
                .registerSubtype(EWalletAccount.class, "EWalletAccount");

        return new GsonBuilder()
                .registerTypeAdapterFactory(accountFactory)
                .setPrettyPrinting()
                .create();
    }

    public static Gson getGson() {
        return gson;
    }
}
