import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Database.createTables();
        ATM atm = new ATM();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose Option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    atm.createAccount();
                    break;

                case 2:
                    Account acc = atm.login();
                    if (acc == null) break;

                    while (true) {
                        System.out.println("\n--- ATM Operations ---");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. Check Balance");
                        System.out.println("4. Logout");
                        System.out.print("Choose Option: ");

                        int op = sc.nextInt();

                        switch (op) {
                            case 1: atm.deposit(acc); break;
                            case 2: atm.withdraw(acc); break;
                            case 3: atm.checkBalance(acc); break;
                            case 4: System.out.println("Logged Out"); break;
                            default: System.out.println("Invalid Option");
                        }

                        if (op == 4) break;
                    }
                    break;

                case 3:
                    System.out.println("Thank you");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option");
            }
        }
    }
}
