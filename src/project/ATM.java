package project;

import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner user = new Scanner(System.in);

        UserAccount[] users = {
                new UserAccount(1234, 5000),
                new UserAccount(1111, 7000),
                new UserAccount(2222, 10000)
        };

        int attempts = 0;
        int index = -1;

        while (attempts < 3) {
            System.out.print("Enter your PIN: ");
            int enteredPin = user.nextInt();

            for (int i = 0; i < users.length; i++) {
                if (users[i].getPin() == enteredPin) {
                    index = i;
                    break;
                }
            }

            if (index != -1) {
                break;
            } else {
                attempts++;
                System.out.println("Wrong PIN! Attempts left: " + (3 - attempts));
            }
        }

        if (index == -1) {
            System.out.println("Card Blocked!");
            user.close();
            return;
        }
        

        int choice;
        int dailyLimit = 5000;

        do {
            System.out.println("\n=== ATM MENU ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Change PIN");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = user.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Balance: ₹" + users[index].getBalance());
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    int dep = user.nextInt();
                    System.out.print("Confirm Deposit? (1-Yes / 2-No): ");
                    if (user.nextInt() == 1) {
                        users[index].deposit(dep);
                        System.out.println("Deposit Successful");
                    }
                    break;

                case 3:
                    System.out.print("Enter withdraw amount: ");
                    int w = user.nextInt();

                    if (w > dailyLimit) {
                        System.out.println("Daily limit exceeded!");
                        break;
                    }

                    System.out.print("Confirm Withdraw? (1-Yes / 2-No): ");
                    if (user.nextInt() == 1) {
                        if (users[index].withdraw(w)) {
                            dailyLimit -= w;
                            System.out.println("Please collect cash");
                        } else {
                            System.out.println("Insufficient balance");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter new PIN: ");
                    int newPin = user.nextInt();
                    users[index].setPin(newPin);
                    System.out.println("PIN changed successfully");
                    break;

                case 5:
                    users[index].showMiniStatement();
                    break;

                case 6:
                    System.out.println("Thank you! Final Balance: ₹" +
                            users[index].getBalance());
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 6);

        user.close();
    }
}
