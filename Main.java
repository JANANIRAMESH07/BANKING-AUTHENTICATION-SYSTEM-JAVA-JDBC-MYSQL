import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Authservices auth = new Authservices();
        BankService bank = new BankService();

        while (true) {
            System.out.println("\n--- Online Banking System ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter username: ");
                String u = sc.nextLine();
                System.out.print("Enter password: ");
                String p = sc.nextLine();

                if (auth.register(u, p)) {
                    System.out.println("Registered successfully!");
                }

            } else if (choice == 2) {
                System.out.print("Username: ");
                String u = sc.nextLine();
                System.out.print("Password: ");
                String p = sc.nextLine();

                int userId = auth.login(u, p);

                if (userId == -1) {
                    System.out.println("Invalid login!");
                } else {
                    System.out.println("Login successful!");
                    bank.createAccount(userId);  // Create if not exists

                    userMenu(sc, bank, userId);
                }
            } else {
                break;
            }
        }
    }

    static void userMenu(Scanner sc, BankService bank, int userId) {
        while (true) {
            System.out.println("\n--- Banking Menu ---");
            System.out.println("1. View Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transactions");
            System.out.println("5. Logout");
            System.out.print("Choice: ");

            int c = sc.nextInt();

            if (c == 1) {
                System.out.println("Balance: " + bank.getBalance(userId));

            } else if (c == 2) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                bank.deposit(userId, amt);

            } else if (c == 3) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                bank.withdraw(userId, amt);

            } else if (c == 4) {
                bank.showTransactions(userId);

            } else if (c == 5) return;
        }
    }
}
