import java.util.Scanner;

class BankAccount {
    int accountNo;
    String name;
    double balance;

    void createAccount(int a, String n, double b) {
        accountNo = a;
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount deposited successfully");
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn successfully");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void display() {
        System.out.println("Account No: " + accountNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

class BankDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccount b = new BankAccount();

        System.out.print("Enter Account Number: ");
        int a = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double bal = sc.nextDouble();

        b.createAccount(a, n, bal);

        System.out.print("Enter deposit amount: ");
        double d = sc.nextDouble();
        b.deposit(d);

        System.out.print("Enter withdrawal amount: ");
        double w = sc.nextDouble();
        b.withdraw(w);

        System.out.println("\nAccount Details:");
        b.display();
        sc.close();
    }
}
