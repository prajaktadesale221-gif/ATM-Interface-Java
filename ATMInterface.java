import java.util.Scanner;

public class ATMInterface {

    private User user;

    public ATMInterface(User user) {
        this.user = user;
    }

    public boolean login() {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== ATM LOGIN =====");

        System.out.print("Enter User ID: ");
        String id = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        if (id.equals(user.getUserId()) &&
            pin.equals(user.getUserPin())) {

            System.out.println("Login Successful!");

            return true;
        }

        System.out.println("Wrong User ID or PIN");

        return false;
    }
}