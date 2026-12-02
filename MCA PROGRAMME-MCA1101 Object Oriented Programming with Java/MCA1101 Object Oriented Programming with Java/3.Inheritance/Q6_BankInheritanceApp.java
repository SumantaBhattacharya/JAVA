/*6. Assume that a Bank maintains two kinds of accounts 
for its customers, 
one called savings account 
and the other current account. 

The savings account provides 
compound interest and 
withdrawal facilities.  

The current account provides no interest. 
Current account holders should maintain balance 
and if the balance falls below this level, 
a service charge is imposed.

o Create a class Account 
that stores 
customers name, 
account number 
and type of the account. 

From this derive the classes 
CurAccount and 
SavAccount 
to make them more specific to their requirements.  
o 

Include the necessary methods 
in order to achieve the following tasks: 
Assign initial values 

Accept deposit from a customer 
and update the balance 
Permit withdrawal and update the balance 

Compute and deposit interest 
Check for the minimum balance, 
impose penalty, if necessary, and update it. 
Display the balance 
o 
Write a program that creates an array of Bank Account 
and displays a menu 
that lets a new account to be created, 
perform deposit 
and withdrawal transactions 
on the basis of account number, 
display the balance of account holder 
for whom the account number is provided.*/

// Create a class Account that stores customers name, account number and type of the account.

import java.util.Scanner;

class Account {
    // Include the necessary methods Assign initial values 

    protected String customerName;
    protected int accountNumber;
    protected String accountType;

    // Accept deposit from a customer and 
    // update the "balance" 
    // Permit withdrawal and 
    // update the "balance"
    protected double balance;

    public Account(String customerName, int accountNumber, String accountType, double balance) {
        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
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
            if (amount <= balance) {// then can only withdraw
                balance = balance - amount;
            }else{
                 System.out.println("Insufficient Balance!, cannot withdraw!");
            }
        }else{
            System.out.println("Invalid withdrawal amount! Please try again");
        }
    }

    void display() {
        System.out.println("Depositor Name: " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance Amount: " + balance);
    }

}


// From this derive the classes CurAccount to make them more specific to their requirements.  
// The current account provides no interest. Current account holders should maintain balance 
// and if the balance falls below this level, 
// a service charge is imposed.
class CurAccount extends Account {
    // Include the necessary methods 
    // in order to achieve the following tasks: 
    // Assign initial values 

    public CurAccount(String customerName, int accountNumber, double balance) {
        super(customerName, accountNumber, "Current", balance);
    }
    
    /*Current account holders should maintain balance 
    and if the balance falls below this level, 
    a service charge is imposed.*/

    int minimumBalance = 2000;
    int serviceCharge = 100;

    public void checkMinimumBalance() {
        if (balance < minimumBalance) {
            balance = balance - serviceCharge;
        }
    }

    public void withdraw(double amount) {
        super.withdraw(amount);
        checkMinimumBalance(); // check account balance deduct service charge if needed
    }

}

// From this derive the classes SavAccount to make them more specific to their requirements.  
// The savings account provides compound interest and withdrawal facilities. 
class SavAccount extends Account {
    public SavAccount(String customerName, int accountNumber, double balance) {
        super(customerName, accountNumber, "Savings", balance);
    }

    // The savings account provides compound interest and withdrawal facilities. 
    public void addInterest() {
        double interest = balance * 0.05; // 5% interest
        balance = balance + interest;
        System.out.println("Interest added: " + interest + " | New Balance: " + balance);
    }

    // SavAccount extends Account, so it inherits withdraw()

}

public class Q6_BankInheritanceApp {
    public static void main(String[] args) {
        /*Write a program that creates an array of Bank Account 
        and displays a menu 
        that lets a new account to be created, 
        perform deposit 
        and withdrawal transactions 
        on the basis of account number, 
        display the balance of account holder 
        for whom the account number is provided.*/
        
        // System.out.print("Enter the number of customers: ");
        // int numCustomers = sc.nextInt();
        
        Account[] accounts = new Account[255];

        // to count the number of accounts
        int count = 0; // we need a counter other NullPointerException for it the iteration goes to a null values which is not filled

        int choice;

        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Balance");
            System.out.println("5. Add Interest");
            System.out.println("6. Exit");
        
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    if (count >= accounts.length) {
                        System.out.println("Bank database is full!");
                        break;
                    }
                    System.out.print("Customer Name: ");
                    String customerName = sc.next();
        
                    System.out.print("Account Number: ");
                    int accountNumber = sc.nextInt();
        
                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();
                    
                    System.out.print("Account Type 1 for Savings, 2 for Current: ");

                    int accountType = sc.nextInt();

                    if (accountType == 1) {
                        accounts[count] = new SavAccount(customerName, accountNumber, balance);
                    }else if (accountType == 2) {
                        accounts[count] = new CurAccount(customerName, accountNumber, balance);
                    } else {
                        System.out.println("Invalid account type!");
                        break;
                    }

                    count++;
                    System.out.println("Account created successfully!");

                    break;
                }
                case 2: {
                    System.out.print("Account Number: ");
                    int accountNumber = sc.nextInt();
        
                    System.out.print("Deposit Amount: ");
                    double depAmount = sc.nextDouble();

                    boolean isCustomer = false;

                    for (int i = 0; i < count; i++) {
                        if (accounts[i].accountNumber == accountNumber) {
                            accounts[i].Deposit(depAmount);

                            isCustomer = true;

                            break;
                        }
                    }

                    if (isCustomer == false) {
                        System.err.println("Customer account is not to be found");
                    }
                    
                    break;
                }
                
                case 3: { // Withdraw
                
                    System.out.print("Account Number: ");
                    int accountNumber = sc.nextInt();
    
                    System.out.print("Withdraw Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    boolean isCustomer = false;

                    if (withdrawAmount != 0) {
                        // perform withdrawal transactions on the basis of account number
                        for (int i = 0; i < count; i++) {
                            if (accounts[i].accountNumber == accountNumber) {
                                accounts[i].withdraw(withdrawAmount);
                                isCustomer = true;
                                break;
                            }
                        }
                    }

                    if (isCustomer == false) {
                        System.err.println("Customer account is not to be found");
                    }

                    break;
                }
 
                case 4: {// 4. Display Balance
                    System.out.print("Account Number: ");
                    int accountNumber = sc.nextInt();
                    
                    boolean isCustomer = false;
                    for (int i = 0; i<=count -1; i++){
                        if (accounts[i].accountNumber == accountNumber) {
                            accounts[i].display();
                            isCustomer = true;

                            break;
                        }
                    }

                    if (isCustomer == false) {
                        System.err.println("Customer account is not to be found");
                    }

                    break;
                }
                case 5: {// 5. Add Interest
                    System.out.print("Account Number: ");
                    int accountNumber = sc.nextInt();
                    
                    boolean isCustomer = false;

                    for (int i = 0; i<=count -1; i++){
                        if (accounts[i].accountNumber == accountNumber) {
                            isCustomer = true;

                            if (accounts[i] instanceof SavAccount) {
                                ((SavAccount) accounts[i]).addInterest();
                            }else{
                                System.out.println("Interest only for Savings Account");
                            }

                            break;
                        }
                    }

                    if (isCustomer == false) {
                        System.err.println("Customer account is not to be found");
                    }

                    break;
                }

                case 6: {
                    System.out.println("Exiting System...");
                    break;
                }

                default:{
                    System.out.println("Invalid input, Please try again");
                }

            }

        } while (choice != 6); // keep repeating the menu as long as the choice is not 6

        sc.close();

    }
}
