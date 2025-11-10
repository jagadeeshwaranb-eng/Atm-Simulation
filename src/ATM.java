import java.sql.*;
import java.util.Scanner;

public class ATM {
    Scanner sc = new Scanner(System.in);

    public void createAccount() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Set PIN: ");
        String pin = sc.nextLine();

        String query = "INSERT INTO accounts(name, pin, balance) VALUES(?,?,?)";

        try (Connection conn = Database.connect(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name);
            ps.setString(2, pin);
            ps.setDouble(3, 0.0);
            ps.executeUpdate();
            System.out.println("Account Created Successfully");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public Account login() {
        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        String query = "SELECT * FROM accounts WHERE id=? AND pin=?";

        try (Connection conn = Database.connect(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, id);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful");
                return new Account(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("pin"),
                    rs.getDouble("balance")
                );
            } else {
                System.out.println("Invalid ID or PIN");
                return null;
            }
        } catch (Exception e) {
            System.out.println("Login Error: " + e.getMessage());
            return null;
        }
    }

    public void deposit(Account acc) {
        System.out.print("Enter Amount to Deposit: ");
        double amt = sc.nextDouble();

        double newBal = acc.balance + amt;

        updateBalance(acc.id, newBal);
        System.out.println("Amount Deposited. Current Balance = " + newBal);
    }

    public void withdraw(Account acc) {
        System.out.print("Enter Amount to Withdraw: ");
        double amt = sc.nextDouble();

        if (amt > acc.balance) {
            System.out.println("Insufficient Balance");
            return;
        }

        double newBal = acc.balance - amt;

        updateBalance(acc.id, newBal);
        System.out.println("Withdrawal Successful. Current Balance = " + newBal);
    }

    public void checkBalance(Account acc) {
        System.out.println("Current Balance: ₹" + acc.balance);
    }

    private void updateBalance(int id, double balance) {
        String query = "UPDATE accounts SET balance=? WHERE id=?";
        try (Connection conn = Database.connect(); PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setDouble(1, balance);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Balance Update Error: " + e.getMessage());
        }
    }
}
