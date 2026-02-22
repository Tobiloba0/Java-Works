import BankAccount.Banks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class BankAccountTest {
    CentralBank cbn;
    Bank firstBank;
    Bank gtBank;
    Bank accessBank;

    @BeforeEach
    void beginTest(){
        cbn = new CentralBank();

        firstBank = cbn.createBank(Banks.FIRSTBANK.getBankName());
        gtBank = cbn.createBank(Banks.GTBANK.getBankName());
        accessBank = cbn.createBank(Banks.ACCESSBANK.getBankName());


        firstBank.createAccount("08134982384", "Tobiloba", "1234");
        gtBank.createAccount("08105027818", "Tunde", "0000");
        accessBank.createAccount("08033451795", "Ayobami", "4444");
    }
    @Test
    void testThatWhenAccountsAreCreatedBalanceIsZero(){
        assertEquals(BigDecimal.ZERO, firstBank.getBalance("08134982384", "1234"));
        assertEquals(BigDecimal.ZERO, gtBank.getBalance("08105027818","0000"));
        assertEquals(BigDecimal.ZERO, accessBank.getBalance("08033451795","4444"));
    }

    @Test
    void testThatICanTransferFromGTBankToFirstBank(){
        firstBank.deposit("08134982384", BigDecimal.valueOf(8000));
        cbn.transferToOtherBank(Banks.FIRSTBANK.getBankName(), Banks.GTBANK.getBankName(), "08134982384","08105027818", BigDecimal.valueOf(3000), "1234");
        assertEquals(BigDecimal.valueOf(3000), gtBank.getBalance("08105027818","0000"));
    }

    @Test
    void testThatWhenIDeposit4kIntoFirstBankAccountMyBalanceIs2K(){
        assertEquals(BigDecimal.ZERO, firstBank.getBalance("08134982384","1234"));
        firstBank.deposit("08134982384", BigDecimal.valueOf(4000));
        assertEquals(BigDecimal.valueOf(4000), firstBank.getBalance("08134982384", "1234"));
    }
    @Test
    void testThatWhenIDeposit3kThen4kIntoFirstBankAccountMyBalanceIs7K(){
        assertEquals(BigDecimal.ZERO, firstBank.getBalance("08134982384","1234"));
        firstBank.deposit("08134982384", BigDecimal.valueOf(4000));
        firstBank.deposit("08134982384", BigDecimal.valueOf(3000));
        assertEquals(BigDecimal.valueOf(7000), firstBank.getBalance("08134982384", "1234"));
    }
    @Test
    void testThatWhenIDeposit2kIntoGTAccountMyBalanceIsIncreased(){
        assertEquals(BigDecimal.ZERO, gtBank.getBalance("08105027818","0000"));
        gtBank.deposit("08105027818", BigDecimal.valueOf(4000));
        assertEquals(BigDecimal.valueOf(4000), gtBank.getBalance("08105027818", "0000"));
    }
    @Test
    void testThatWhenIDeposit3kThen9kIntoGTAccountMyBalanceIs12k(){
        assertEquals(BigDecimal.ZERO, gtBank.getBalance("08105027818","0000"));
        gtBank.deposit("08105027818", BigDecimal.valueOf(3000));
        gtBank.deposit("08105027818", BigDecimal.valueOf(9000));
        assertEquals(BigDecimal.valueOf(12000), gtBank.getBalance("08105027818", "0000"));
    }
    @Test
    void testThatWhenIDeposit2kInAccessBankAndThen5kMyBalanceIs7k(){
        assertEquals(BigDecimal.ZERO,accessBank.getBalance("08033451795","4444"));
        accessBank.deposit("08033451795",BigDecimal.valueOf(2000));
        accessBank.deposit("08033451795",BigDecimal.valueOf(5000));
        assertEquals(BigDecimal.valueOf(7000), accessBank.getBalance("08033451795","4444"));
    }
    @Test
    void testThatWhenIDeposit2kIntoAGTAccountAndThen5kMyBalanceIs7k(){
        assertEquals(BigDecimal.ZERO,gtBank.getBalance("08105027818","0000"));
        gtBank.deposit("08105027818",BigDecimal.valueOf(2000));
        gtBank.deposit("08105027818",BigDecimal.valueOf(5000));
        assertEquals(BigDecimal.valueOf(7000), gtBank.getBalance("08105027818","0000"));
    }
    @Test
    void testThatWhenICanDeposit5kToFirstBankThenWithdraw3kMyBalanceIs2k(){
        assertEquals(BigDecimal.ZERO,firstBank.getBalance("08134982384","1234"));
        firstBank.deposit("08134982384",BigDecimal.valueOf(5000));
        firstBank.withdraw("08134982384",BigDecimal.valueOf(3000), "1234");
        assertEquals(BigDecimal.valueOf(2000), firstBank.getBalance("08134982384","1234"));
    }
    @Test
    void testThatWhenIDeposit5kToAGTAccountThenWithdraw3kMyBalanceIs2k(){
        assertEquals(BigDecimal.ZERO,gtBank.getBalance("08105027818","0000"));
        gtBank.deposit("08105027818",BigDecimal.valueOf(5000));
        gtBank.withdraw("08105027818",BigDecimal.valueOf(3000), "0000");
        assertEquals(BigDecimal.valueOf(2000), gtBank.getBalance("08105027818","0000"));
    }
    @Test
    void testThatICannotWithdrawWhenBalanceIsAtZeroFromFirstBankAcount(){
        assertEquals(BigDecimal.ZERO,firstBank.getBalance("08134982384","1234"));
        assertThrows(IllegalStateException.class,()-> firstBank.withdraw("08134982384",BigDecimal.valueOf(3000), "1234"));
    }
    @Test
    void testThatICannotWithdrawWhenBalanceIsAtZeroFromGTAccount(){
        assertEquals(BigDecimal.ZERO,gtBank.getBalance("08105027818","0000"));
        assertThrows(IllegalStateException.class,()-> gtBank.withdraw("08105027818",BigDecimal.valueOf(3000), "0000"));
    }

    @Test
    void testThatWhenIDeposit9KInFirstBankAndThenTransfer4kToAGTAccountMyBalanceIs5k() {
        assertEquals(BigDecimal.ZERO, firstBank.getBalance("08134982384","1234"));
        firstBank.deposit("08134982384",BigDecimal.valueOf(9000));
        assertEquals(BigDecimal.valueOf(9000), firstBank.getBalance("08134982384","1234"));
        cbn.transferToOtherBank(Banks.FIRSTBANK.getBankName(), Banks.GTBANK.getBankName(), "08134982384", "08105027818", BigDecimal.valueOf(4000), "1234");
        assertEquals(BigDecimal.valueOf(4000), gtBank.getBalance("08105027818","0000"));
        assertEquals(BigDecimal.valueOf(5000), firstBank.getBalance("08134982384","1234"));
    }
    @Test
    void testThatWhenIDeposit9KInFirstBankAndThenTransfer3kToAccessAccountMyBalanceIs6k() {
        assertEquals(BigDecimal.ZERO, firstBank.getBalance("08134982384","1234"));
        firstBank.deposit("08134982384",BigDecimal.valueOf(9000));
        assertEquals(BigDecimal.valueOf(9000), firstBank.getBalance("08134982384","1234"));
        cbn.transferToOtherBank(Banks.FIRSTBANK.getBankName(), Banks.ACCESSBANK.getBankName(), "08134982384", "08033451795", BigDecimal.valueOf(3000), "1234");
        assertEquals(BigDecimal.valueOf(3000), accessBank.getBalance("08033451795","4444"));
        assertEquals(BigDecimal.valueOf(6000), firstBank.getBalance("08134982384","1234"));
    }
}
