import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class Bank{
    private final String bankName;
    private final Map<String, Account> bankAccount;


    public Bank(String bankName){
        this.bankName = bankName;
        bankAccount = new HashMap<>();
    }

    public Account createAccount(String phoneNumber, String userName, String pin) {
        if(isExist(phoneNumber)){
            throw new IllegalArgumentException("Account already exist");
        }
        Account account = new Account(phoneNumber, userName, pin);
        bankAccount.put(phoneNumber, account);
        return account;
    }

    private boolean isExist(String phoneNumber) {
        return bankAccount.containsKey(phoneNumber);
    }


    public Account findAccount(String phoneNumber){
        Account account = bankAccount.get(phoneNumber);
        if (account == null){
            throw new IllegalArgumentException("Account not found");
        }
        return account;
    }

    public void deposit(String phoneNumber, BigDecimal amount) {
        Account account = findAccount(phoneNumber);
        account.deposit(amount);
    }

    public void withdraw(String phoneNumber, BigDecimal amount, String pin) {
        Account account = findAccount(phoneNumber);
        account.withdraw(amount, pin);
    }

    public BigDecimal getBalance(String accountNumber, String pin) {
        Account account = findAccount(accountNumber);
        return account.getBalance(pin);
    }

    public void transfer(String fromAcc, String toAcc, BigDecimal amount, String pin) {
        Account senderAccount = findAccount(fromAcc);
        Account receiverAccount = findAccount(toAcc);

        senderAccount.withdraw(amount, pin);
        receiverAccount.deposit(amount);
    }

    public void removeAccount(String phoneNumber){
        Account removedAccount = bankAccount.remove(phoneNumber);
        if(removedAccount == null){
            throw new IllegalArgumentException("Account not found");
        }
    }
}