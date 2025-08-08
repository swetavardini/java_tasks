import java.util.ArrayList;

public class User {
    private String accountHolderName;
    private String mobileNumber;
    private String accountType;
    private int balance;
    private ArrayList<Integer> depositHistory;
    private ArrayList<Integer> withdrawalHistory;

    public User(String accountHolderName, String mobileNumber, String accountType) {
        this.accountHolderName = accountHolderName;
        this.mobileNumber = mobileNumber;
        this.accountType = accountType;
        this.balance = 0;
        this.depositHistory = new ArrayList<>();
        this.withdrawalHistory = new ArrayList<>();
    }

    // Getters
    public String getAccountHolderName() {
        return accountHolderName;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public int getBalance() {
        return balance;
    }

    public ArrayList<Integer> getDepositHistory() {
        return depositHistory;
    }

    public ArrayList<Integer> getWithdrawalHistory() {
        return withdrawalHistory;
    }

    // Methods for deposit and withdrawal
    public void deposit(int amount) {
        balance += amount;
        depositHistory.add(amount);
    }

    public void withdraw(int amount) {
        balance -= amount;
        withdrawalHistory.add(amount);
    }
}