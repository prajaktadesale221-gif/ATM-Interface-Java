import java.util.Scanner;

public class ATM {

    private User user;
    private Transaction transaction;

    public ATM(User user, Transaction transaction) {
        this.user = user;
        this.transaction = transaction;
    }

    public void showMenu() {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== ATM MENU =====");

            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    transaction.showHistory();
                    break;

                case 2:
                    withdraw(sc);
                    break;

                case 3:
                    deposit(sc);
                    break;

                case 4:
                    transfer(sc);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    private void withdraw(Scanner sc) {

        System.out.print("Enter amount: ");

        double amount = sc.nextDouble();

        if (user.withdraw(amount)) {

            transaction.addTransaction(
                    "Withdrawn ₹" + amount
            );

            System.out.println("Withdraw Successful");

            System.out.println("Balance: ₹" + user.getBalance());

        } else {

            System.out.println("Insufficient Balance");
        }
    }

    private void deposit(Scanner sc) {

        System.out.print("Enter deposit amount: ");

        double amount = sc.nextDouble();

        user.deposit(amount);

        transaction.addTransaction(
                "Deposited ₹" + amount
        );

        System.out.println("Deposit Successful");

        System.out.println("Balance: ₹" + user.getBalance());
    }

    private void transfer(Scanner sc) {

        System.out.print("Enter receiver account: ");

        String receiver = sc.next();

        System.out.print("Enter amount: ");

        double amount = sc.nextDouble();

        if (user.withdraw(amount)) {

            transaction.addTransaction(
                    "Transferred ₹" + amount +
                    " to " + receiver
            );

            System.out.println("Transfer Successful");

        } else {

            System.out.println("Insufficient Balance");
        }
    }
}