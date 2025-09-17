package za.co.wethimkcode;

public class CreditAccount extends Account {

    private Money availableBalance;
    private String accountName;

    public CreditAccount() {
        this.accountName = "Credit Account";
        this.availableBalance = new Money(20000_00); // R200.00
    }

    public CreditAccount(String accountName) {
        this.accountName = accountName;
        this.availableBalance = new Money(20_000); // Default balance
    }

    public CreditAccount(String accountName, Money openingBalance) {
        this.accountName = accountName;
        this.availableBalance = openingBalance;
    }

    @Override
    public Money getAvailableBalance() {
        return availableBalance;
    }

    @Override
    public String accountName() {
        return accountName;
    }

    @Override
    public void renameAccount(String accountName) {
        this.accountName = accountName;
    }

    @Override
    public void creditAccount(Money creditAmount) {
        this.availableBalance = this.availableBalance.add(creditAmount);
    }

    @Override
    public void debitAccount(Money debitAmount) {
        this.availableBalance = this.availableBalance.subtract(debitAmount);
    }
}
