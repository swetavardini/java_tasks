import java.util.HashMap;
import java.util.Scanner;

public class Bank1 {

    private static HashMap<Integer, User> users = new HashMap<>();
    private static int accountNumberSeed = 123456;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean val = true;

        System.out.println("Welcome to the Banking System!");

        while (val) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int option = in.nextInt();
            in.nextLine(); // Consume newline

            switch (option) {
                case 1:
                    createAccount(in);
                    break;
                case 2:
                    performAuthenticatedOperation(in, "deposit");
                    break;
                case 3:
                    performAuthenticatedOperation(in, "withdraw");
                    break;
                case 4:
                    performAuthenticatedOperation(in, "transactionHistory");
                    break;
                case 5:
                    val = false;
                    System.out.println("Thank you. Welcome!");
                    break;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }

        in.close();
    }

    static void createAccount(Scanner in) {
        System.out.print("Enter your name: ");
        String accountHolderName = in.nextLine();

        System.out.print("Enter your mobile number: ");
        String mobileNumber = in.nextLine();

        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Zero Balance Account");
        System.out.print("Enter your choice: ");
        int accountTypeOption = in.nextInt();
        in.nextLine(); // Consume newline

        String accountType;
        switch (accountTypeOption) {
            case 1:
                accountType = "Savings Account";
                break;
            case 2:
                accountType = "Zero Balance Account";
                break;
            default:
                System.out.println("Invalid option! Defaulting to Savings Account.");
                accountType = "Savings Account";
        }

        int accountNumber = accountNumberSeed++;
        users.put(accountNumber, new User(accountHolderName, mobileNumber, accountType));

        System.out.println("Account created successfully!");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Mobile Number: " + mobileNumber);
        System.out.println("Account Type: " + accountType);
        System.out.println("Account Number: " + accountNumber);
    }

    static void performAuthenticatedOperation(Scanner in, String operation) {
        System.out.print("Enter your account number: ");
        int accountNumber = in.nextInt();
        in.nextLine(); // Consume newline

        if (!users.containsKey(accountNumber)) {
            System.out.println("Account not found! Please check your account number.");
            return;
        }

        User user = users.get(accountNumber);

        switch (operation) {
            case "deposit":
                deposit(in, user);
                break;
            case "withdraw":
                withdraw(in, user);
                break;
            case "transactionHistory":
                transactionHistory(user);
                break;
            default:
                System.out.println("Invalid operation!");
        }
    }

    static void deposit(Scanner in, User user) {
        System.out.print("Enter the amount to deposit: ");
        int depositAmount = in.nextInt();

        if (depositAmount > 0) {
            user.deposit(depositAmount);
            System.out.println("Deposit successful! Current balance: " + user.getBalance());
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    static void withdraw(Scanner in, User user) {
        System.out.print("Enter the amount to withdraw: ");
        int withdrawalAmount = in.nextInt();

        if (withdrawalAmount > 0 && withdrawalAmount <= user.getBalance()) {
            user.withdraw(withdrawalAmount);
            System.out.println("Withdrawal successful! Current balance: " + user.getBalance());
        } else if (withdrawalAmount > user.getBalance()) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }

    static void transactionHistory(User user) {
        System.out.println("\nTransaction History:");
        System.out.println("Account Holder: " + user.getAccountHolderName());
        System.out.println("Mobile Number: " + user.getMobileNumber());
        System.out.println("Account Type: " + user.getAccountType());
        System.out.println("Current Balance: " + user.getBalance());

        System.out.println("\nDeposits:");
        for (int i = 0; i < user.getDepositHistory().size(); i++) {
            System.out.println((i + 1) + ". " + user.getDepositHistory().get(i));
        }

        System.out.println("\nWithdrawals:");
        for (int i = 0; i < user.getWithdrawalHistory().size(); i++) {
            System.out.println((i + 1) + ". " + user.getWithdrawalHistory().get(i));
        }
    }
}