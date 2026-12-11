package OOPs.Level1;

class BankAccount {
    String accountHolderName;
    long accountNumber;
    double balance;

    public void displayDetails() {
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Balance: " + balance);
    }
}

public class Program2 {
    public static void main(String[] args) {

        BankAccount b = new BankAccount();
        b.accountHolderName = "Ravi";
        b.accountNumber = 87654329876L;
        b.balance = 78000.00;

        b.displayDetails();

    }
}
