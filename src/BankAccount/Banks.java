package BankAccount;

public enum Banks {
    FIRSTBANK("firstBank"),
    GTBANK("gtBank"),
    ACCESSBANK("accessBank");

    private String bankName;

    Banks(String bankName){
        this.bankName = bankName;
    }
    public String getBankName(){
        return bankName;
    }

}
