/**
 * Subclass of BankAccount representing a checking account
 * Supports overdraft withdrawals with a $30 fee and carries interest rate
 */
public class CheckingAccount extends BankAccount {

    private static final double OVERDRAFT_FEE = 30.00;

    private double interestRate;

    // Creates CheckingAccount with specified annual interest rate
    public CheckingAccount(double interestRate) {
        super();
        this.interestRate = interestRate;
    }

    // Setter
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Getter
    public double getInterestRate() {
        return interestRate;
    }

    // Processes a withdrawal. If negative balance, $30 overdraft fee is charged
    public void processWithdrawal(double amount) {
        withdrawal(amount);
        if (getBalance() < 0) {
            withdrawal(OVERDRAFT_FEE);
            System.out.printf("Overdraft fee charged!\nNew balance: $%.2f%n", getBalance());
        }
    }

    // Displays superclass account attributes plus interest rate
    public void displayAccount() {
        accountSummary();
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
        System.out.println("=====================================");
    }
}