package project;

public class UserAccount {

    private int pin;
    private int balance;

    private String[] miniStatement = new String[5];
    private int statementIndex = 0;

    public UserAccount(int pin, int balance) {
        this.pin = pin;
        this.balance = balance;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int newPin) {
        pin = newPin;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
        addStatement("Deposited: ₹" + amount);
    }

    public boolean withdraw(int amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        addStatement("Withdrawn: ₹" + amount);
        return true;
    }

    private void addStatement(String msg) {
        if (statementIndex < 5) {
        	miniStatement[statementIndex] = msg;
        	statementIndex = statementIndex + 1;

        }
    }

    public void showMiniStatement() {
        System.out.println("\n--- Mini Statement ---");
        for (int i = 0; i < statementIndex; i++) {
            System.out.println(miniStatement[i]);
        }
        if (statementIndex == 0) {
            System.out.println("No transactions yet.");
        }
    }
}

