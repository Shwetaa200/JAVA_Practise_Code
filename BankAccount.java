class BankAccount {

    // Private variables
    private String accountHolderName;
    private int accountNumber;
    private double balance;

    // Default constructor
    BankAccount() {
    }

    // Parameterized constructor
    BankAccount(String name, int accNo, double bal) {
        this.accountHolderName = name;
        this.accountNumber = accNo;
        this.balance = bal;
    }

    // Getter and Setter methods
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String name) {
        this.accountHolderName = name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accNo) {
        this.accountNumber = accNo;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Account balance cannot be negative");
        }
    }

    // Display method
    public void display() {
        System.out.println("Name: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {

        // Using parameterized constructor
        BankAccount ba = new BankAccount("Karan", 12312, 900000);
        ba.display();

        // Using setters
        BankAccount ba2 = new BankAccount();
        ba2.setAccountHolderName("Shweta");
        ba2.setAccountNumber(12345);
        ba2.setBalance(600000);
        ba2.display();
    }
}