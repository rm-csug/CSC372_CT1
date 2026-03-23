/**
 * Test class for BankAccount and CheckingAccount
 */
public class BankAccountTest {
    public static void main(String[] args) {
        // BankAccount
        System.out.println("1. Test BankAccount:\n");
        BankAccount acct1 = new BankAccount();
        acct1.setFirstName("Alice");
        acct1.setLastName("Smith");
        acct1.setAccountID(1001);
        acct1.deposit(500.00);
        acct1.withdrawal(150.00);
        acct1.accountSummary();
        System.out.println();

        // CheckingAccount
        System.out.println("2. Test CheckingAccount (No Overdraft):\n");
        CheckingAccount chk1 = new CheckingAccount(1.75);
        chk1.setFirstName("Bob");
        chk1.setLastName("Johnson");
        chk1.setAccountID(2001);
        chk1.deposit(1000.00);
        chk1.processWithdrawal(200.00);
        chk1.displayAccount();
        System.out.println();

        System.out.println("3. Test CheckingAccount (Overdraft):\n");
        CheckingAccount chk2 = new CheckingAccount(2.50);
        chk2.setFirstName("Carol");
        chk2.setLastName("Williams");
        chk2.setAccountID(2002);
        chk2.deposit(100.00);
        chk2.processWithdrawal(250.00);
        chk2.displayAccount();
        System.out.println();

        System.out.println("4. Test CheckingAccount (Multiple Deposits + Overdraft):\n");
        CheckingAccount chk3 = new CheckingAccount(3.00);
        chk3.setFirstName("David");
        chk3.setLastName("Brown");
        chk3.setAccountID(3003);
        chk3.deposit(200.00);
        chk3.deposit(75.50);
        chk3.processWithdrawal(50.00);
        chk3.processWithdrawal(500.00);
        chk3.displayAccount();
    }
}