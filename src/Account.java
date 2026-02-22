import java.math.BigDecimal;

public class Account {
    private final String phoneNumber;
    private final String userName;
    private BigDecimal balance;
    private final String pin;

    public Account(String phoneNumber, String userName, String pin) {
        this.phoneNumber = validatePhoneNumber(phoneNumber);
        this.userName = validateUserName(userName);
        this.balance = BigDecimal.ZERO;
        this.pin = pin;
    }

    public BigDecimal getBalance(String inputPin) {
        validatePin(inputPin);
        return balance;
    }

    public String validateUserName(String userName){
        if(userName == null){
            throw new IllegalArgumentException("Username cannot be empty");
        }
        return userName;
    }
    public String validatePhoneNumber(String phoneNumber){
        if (!phoneNumber.matches("\\d{11}")){
            throw new IllegalArgumentException("Invalid phoneNumber");
        }
        return phoneNumber;
    }
    public void deposit(BigDecimal amount) {
        validateAmount(amount);
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount, String inputPin) {
        validateAmount(amount);
        validatePin(inputPin);
        if (balance.compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient funds");
        }
        balance = balance.subtract(amount);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
    }

    private void validatePin(String inputPin) {
        if (!pin.equals(inputPin)) {
            throw new SecurityException("Invalid PIN");
        }
    }
}