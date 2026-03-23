/**
 * Superclass of general bank account
 */
public class BankAccount {
    private String firstName;
    private String lastName;
    private int    accountID;
    private double balance;

    // Initializes a new account with a zero balance
    public BankAccount() {
        this.balance = 0.0;
    }

    // Deposits given amount into account
    public void deposit(double amount) {
        balance += amount;
    }

    // Withdraws given amount from account
    public void withdrawal(double amount) {
        balance -= amount;
    }

    // Setters
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName)   { this.lastName  = lastName;  }
    public void setAccountID(int accountID)    { this.accountID = accountID; }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public int    getAccountID() { return accountID; }
    public double getBalance()   { return balance;   }

    // Prints formatted summary of account information
    public void accountSummary() {
        System.out.println("========== Account Summary ==========");
        System.out.println("Name:       " + firstName + " " + lastName);
        System.out.println("Account#:   " + accountID);
        System.out.printf( "Balance:    $%.2f%n", balance);
        System.out.println("=====================================");
    }
}