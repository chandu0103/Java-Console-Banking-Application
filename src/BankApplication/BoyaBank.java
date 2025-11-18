package BankApplication;
import java.util.*;

//====================== ACCOUNT CLASS ======================
class Account{
	private static int accCounter=1000;
	private String holderName;
	private int accountNumber;
	private String idProof;
    private double balance;
    private int age;
    
    public Account(String holderName, String idProof, int age) {
        this.accountNumber = accCounter++;
        this.holderName = holderName;
        this.idProof = idProof;
        this.balance = 0.0;
        this.age=age;
    }
    public String getHolderName() {
        return holderName;
    }
    public int getAccountNumber() { 
    	return accountNumber; 
    	}
    public String getIdProof() {
        return idProof;
    }
    public double getBalance() { 
    	return balance; 
    	}
    public int getAge() {
        return age;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    public String toString() {
        return "Account No: " + accountNumber +
                "\nHolder Name: " + holderName +
                "\nID Proof: " + idProof +
                "\nAge: " + age +
                "\nBalance: " + balance;
    }
    
}
//====================== BANK CLASS ======================
class Bank {
	private Map<Integer, Account> accounts = new HashMap<>();
    private Map<String, Integer> loginMap = new HashMap<>();
    
    public Account createAccount(String name, String idProof, int age) {
        Account account = new Account(name, idProof, age);
        accounts.put(account.getAccountNumber(), account);
        loginMap.put(idProof, account.getAccountNumber());
        return account;
    }

    public Account getAccount(int accNo) {
        return accounts.get(accNo);
    }

    public Integer login(String idProof) {
        return loginMap.get(idProof);
    }

    public boolean closeAccount(int accNo) {
        Account acc = accounts.get(accNo);
        if (acc != null) {
            loginMap.remove(acc.getIdProof());
            accounts.remove(accNo);
            return true;
        }
        return false;
    }
}
//----------------------------Main Method Class---------------------------------------------------------------------
public class BoyaBank {
	
	static Scanner sc=new Scanner(System.in);
	static Bank bank = new Bank();

	public static void main(String[] args) {

		while(true) {
			while (true) {
	            System.out.println("\n===== WELCOME to BOYA BANK =====");
	            System.out.println("\n1. Existing Customer");
	            System.out.println("2. New Customer");
	            System.out.println("3. Exit");
	            System.out.print("\nChoose Correct Option: ");

	            int custType = sc.nextInt();
	            
	            if (custType == 1) {
	                login();
	            } 
	            else if (custType == 2) {
	                createAccount();
	            } 
	            else if (custType == 3) {
	                System.out.println("\nThank you for banking with BOYA BANK!");
	                return;
	            } 
	            else {
	                System.out.println("\nInvalid choice. Please choose correct input");
	            }
			}}
	    }
	// ====================== LOGIN SYSTEM ======================
		private static void login() {
	        sc.nextLine();
	        System.out.print("Enter your Aadhaar/PAN to login: ");
	        String id = sc.nextLine();

	        Integer accNo = bank.login(id);
	        if (accNo != null) {
	        	Account acc = bank.getAccount(accNo);
	            System.out.println("Login Successful! Welcome "+acc.getHolderName());
	            existingCustomerMenu(accNo);
	        } else {
	            System.out.println("Invalid Aadhaar/PAN! No account found.");
	        }
	    }
		// ====================== EXISTING CUSTOMER MENU ======================
		private static void existingCustomerMenu(int accNo) {
	        while (true) {
	            System.out.println("\n===== CUSTOMER MENU =====");
	            System.out.println("1. View Balance");
	            System.out.println("2. Check Account Type");
	            System.out.println("3. Withdraw");
	            System.out.println("4. Deposit");
	            System.out.println("5. Close Account");
	            System.out.println("6. Logout");
	            System.out.print("Choose Option: ");

	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1: viewBalance(accNo); break;
	                case 2: checkMajorMinor(accNo); break;
	                case 3: withdraw(accNo); break;
	                case 4: deposit(accNo); break;
	                case 5: closeAccount(accNo); return;
	                case 6: return;
	                default: System.out.println("Invalid choice.");
	            }
	        }
	    }

	    // ====================== VIEW BALANCE ======================
	    private static void viewBalance(int accNo) {
	        Account acc = bank.getAccount(accNo);
	        if (acc != null) System.out.println("Balance: " + acc.getBalance());
	    }

	    // ====================== CREATE ACCOUNT ======================
	    private static void createAccount() {
	        sc.nextLine();

	        System.out.print("Enter Holder Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Aadhaar or PAN: ");
	        String idProof = sc.nextLine();

	        System.out.print("Enter Your Age: ");
	        int age = sc.nextInt();

	        Account acc = bank.createAccount(name, idProof, age);
	        System.out.println("\nAccount Created Successfully!");
            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1. Login         2. Home Page");

            int choice = sc.nextInt();

            switch (choice) {
                case 1: login();; break;
                case 2: return;
                default: System.out.println("Invalid choice.");
            }
	        System.out.println(acc);
	        System.out.println("\nPlease login now.");
	        login();
	    }

	    // ====================== CHECK MAJOR/MINOR ======================
	    private static void checkMajorMinor(int accNo) {
	        Account acc = bank.getAccount(accNo);

	        if (acc.getAge() >= 18)
	            System.out.println("This is a Major Account.");
	        else
	            System.out.println("This is a Minor Account.");
	    }

	    // ====================== WITHDRAW ======================
	    private static void withdraw(int accNo) {
	        System.out.print("Amount to withdraw: ");
	        double amount = sc.nextDouble();

	        Account acc = bank.getAccount(accNo);

	        boolean success = acc.withdraw(amount);
	        if (success) System.out.println("Withdraw Successful!");
	        else System.out.println("Insufficient Balance!");
	    }

	    // ====================== DEPOSIT ======================
	    private static void deposit(int accNo) {
	        System.out.print("Amount to deposit: ");
	        double amount = sc.nextDouble();

	        Account acc = bank.getAccount(accNo);
	        acc.deposit(amount);
	        System.out.println("Deposit Successful!");
	    }

	    // ====================== CLOSE ACCOUNT ======================
	    private static void closeAccount(int accNo) {
	        boolean closed = bank.closeAccount(accNo);

	        if (closed) {
	            System.out.println("Account Closed Successfully!");
	        } else {
	            System.out.println("Account not found!");
	        }
	    }
	}
