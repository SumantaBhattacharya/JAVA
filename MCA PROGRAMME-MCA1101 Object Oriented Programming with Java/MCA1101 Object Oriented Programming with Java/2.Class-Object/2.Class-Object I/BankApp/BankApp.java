// package BankApp;

import java.util.Scanner;

/*5. Define a class Account to represent a bank account. Include the following members. Instance
Variable: Name of the depositor, Account number, Account type, Balance amount in the
account.
Method: To assign initial values, To deposit an amount, To withdraw an amount after checking
the balance, To display name and balance.
Write a program to test the program for a given number of customers. The program should be
able to search any customer if the account number is provided.*/

// i. Define a class Account
class Account {
    String depositorName;
    public int accountNumber;
    String accountType;
    public double balance;

    // i. Method: To assign initial values (Constructor)
    public Account(String name, 
        int accountNumber, String accountType, 
        double initialBalance){

        this.depositorName = name;
        this.accountNumber = accountNumber; 
        this.accountType = accountType;
        this.balance = initialBalance;

    }

    // ii. Method:To deposit an amount
    void Deposit(double amount){
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Successfully deposited " + amount + ". Updated Balance: " + balance);
        }
    }

    // iv. Method: To withdraw an amount after checking the balance,
    void withdraw(double amount){// amount to withdraw
        if (amount > 0) {
            // checking the balance
            if (balance >= amount) {// then can only withdraw
                balance = balance - amount;
            }else{
                 System.out.println("Insufficient Balance!, cannot withdraw!");
            }
        }else{
            System.out.println("Invalid withdrawal amount! Please try again");
        }
    }

    // v. Method: To display name and balance.
    void display() {
        System.out.println("----------------------------------------");
        System.out.println("Depositor Name : " + depositorName);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Type   : " + accountType);
        System.out.println("Balance Amount : " + balance);
        System.out.println("----------------------------------------");
    }

}


public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of customers: ");
        int numCustomers = sc.nextInt();

        Account[] CustomerAccounts = new Account[numCustomers];

        for (int index = 0; index <= CustomerAccounts.length - 1; index++) {
            System.out.println("\nEnter details for customer " + (index + 1) + ":");
            
            System.out.print("Name of the depositor: ");
            String depositorName = sc.next();

            System.out.print("Account Number: ");
            int accountNumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Account Type: ");
            String accountType = sc.nextLine();

            System.out.print("Initial Balance Amount: ");
            double balance = sc.nextDouble();

            CustomerAccounts[index] = new Account(depositorName, accountNumber, accountType, balance);
        }

        // Testing Deposit & Withdraw on Customer1
        CustomerAccounts[0].Deposit(69000);// the input values will get updated
        CustomerAccounts[0].withdraw(67000);

        // Display all customers
        System.out.println("\n--- All Customer Details ---");
        for (int i = 0; i < CustomerAccounts.length; i++) {
            CustomerAccounts[i].display();
        }

        // search any customer if the account number is provided.

        System.out.print("Account Number: ");
        int accountNumber = sc.nextInt();

        boolean isAccountNumber = false;

        for (int i = 0; i <= CustomerAccounts.length - 1; i++) {
            if(CustomerAccounts[i].accountNumber == accountNumber){
                CustomerAccounts[i].display();
                isAccountNumber = true;
                break;
            }
            // the else here is for everyaccount number
        }

        if (isAccountNumber == false) {
            System.out.println("No customer found with Account Number: " + accountNumber);
        }

        sc.close();

    }
}

/*
Enter the number of customers: 5

Enter details for customer 1:
Name of the depositor: Sumanta
Account Number: 2682005
Account Type: Savings
Initial Balance Amount: 69000

Enter details for customer 2:
Name of the depositor: Sudip
Account Number: 9957066
Account Type: Current
Initial Balance Amount: 67000

Enter details for customer 3:
Name of the depositor: Anita
Account Number: 9101891
Account Type: Savings
Initial Balance Amount: 91000

Enter details for customer 4:
Name of the depositor: Ani
Account Number: 9199570
Account Type: Savings
Initial Balance Amount: 99000

Enter details for customer 5:
Name of the depositor: Suman
Account Number: 8133862
Account Type: Current
Initial Balance Amount: 34000
Successfully deposited 69000.0. Updated Balance: 138000.0

--- All Customer Details ---
----------------------------------------
Depositor Name : Sumanta
Account Number : 2682005
Account Type   : Savings
Balance Amount : 71000.0
----------------------------------------
----------------------------------------
Depositor Name : Sudip
Account Number : 9957066
Account Type   : Current
Balance Amount : 67000.0
----------------------------------------
----------------------------------------
Depositor Name : Anita
Account Number : 9101891
Account Type   : Savings
Balance Amount : 91000.0
----------------------------------------
----------------------------------------
Depositor Name : Ani
Account Number : 9199570
Account Type   : Savings
Balance Amount : 99000.0
----------------------------------------
----------------------------------------
Depositor Name : Suman
Account Number : 8133862
Account Type   : Current
Balance Amount : 34000.0
----------------------------------------
Account Number: 2682005
----------------------------------------
Depositor Name : Sumanta
Account Number : 2682005
Account Type   : Savings
Balance Amount : 71000.0
----------------------------------------
*/
