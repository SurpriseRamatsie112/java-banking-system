package za.co.wethimkcode;

public class SavingsAccount extends Account{

    private static final Money DEFAULT_MIN_BALANCE = new Money(1000);

    private final Money MINBALANCE;
    private Money availableBalance;
    private String accountName;

    public SavingsAccount() {
        accountName = "Savings Account";
        this.availableBalance = Money.ZERO;
        this.MINBALANCE = Money.ZERO;
    }

    public SavingsAccount(Money minbalance, String accountName) {
        MINBALANCE = minbalance;
        this.accountName = accountName;
    }

    public SavingsAccount(String accountName, Money minBALANCE, Money availableBalance) {
        this.accountName = accountName;
        this.MINBALANCE = minBALANCE;
        this.availableBalance = availableBalance;
    }
    public SavingsAccount (String accountName) {
        this.accountName = accountName;
        this.MINBALANCE = Money.ZERO;
        this.availableBalance = Money.ZERO;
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
        if (!insufficientFunds(debitAmount)) this.availableBalance = availableBalance.subtract(debitAmount);
        else System.out.println("Insufficient Funds");
    }

    private boolean insufficientFunds(Money debitAmount) {
        Money resultingBalance = this.availableBalance.subtract(debitAmount);
        return resultingBalance.compareTo(MINBALANCE) < 0;
    }


}