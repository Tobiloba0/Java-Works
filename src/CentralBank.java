
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


public class CentralBank{
    private Map<String, Bank> banks;

    public CentralBank(){
        banks = new HashMap<>();
    }

    public Bank createBank(String bankName) {
        if(isExist(bankName)){
            throw new IllegalArgumentException("Bank already exist");
        }
        Bank bank = new Bank(bankName);
        banks.put(bankName, bank);
        return bank;
    }

    private boolean isExist(String bankName) {
        return banks.containsKey(bankName);
    }

    public Bank findBank(String bankName){
       Bank foundBank = banks.get(bankName);
       if(foundBank == null){
           throw new IllegalArgumentException("Bank does not exist");
       }
       return foundBank;
    }

    public void transferToOtherBank(String senderBankName,String receiverBankName, String senderAccountNumber,String receiverAccountNumber, BigDecimal amount, String senderPin) {
        Bank senderBank = findBank(senderBankName);
        Bank receiverBank = findBank(receiverBankName);

        senderBank.withdraw(senderAccountNumber, amount, senderPin);
        receiverBank.deposit(receiverAccountNumber, amount);
    }

}