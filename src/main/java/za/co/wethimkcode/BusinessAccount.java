package za.co.wethimkcode;

public class BusinessAccount extends Account{

    private Money availableBalance;
    private String accountName;

    public BusinessAccount() {
        accountName = "Business Account";
        availableBalance = Money.ZERO;
    }

    public BusinessAccount(String accountName) {
        this.accountName = accountName;
        this.availableBalance = Money.ZERO;
    }
//    public BusinessAccount(String accountName, Money openingBalance) {
//        this.accountName = accountName;
//        this.availableBalance = openingBalance;
//    }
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
        Money resultingBalance = availableBalance.subtract(debitAmount);

        if (resultingBalance.compareTo(Money.ZERO) < 0) {
            throw new IllegalArgumentException("Account balance cannot be negative");
        }

        this.availableBalance = resultingBalance;
    }

    }
