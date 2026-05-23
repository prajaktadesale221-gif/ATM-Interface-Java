public class Main {

    public static void main(String[] args) {

        User user = new User(
                "admin",
                "1234",
                10000
        );

        Transaction transaction =
                new Transaction();

        ATMInterface atmInterface =
                new ATMInterface(user);

        if (atmInterface.login()) {

            ATM atm =
                    new ATM(user, transaction);

            atm.showMenu();
        }
    }
}