import java.sql.*;

public class BankService {

    public void createAccount(int userId) {
        try (Connection conn = Database.getConnection()) {
            String q = "INSERT INTO accounts(user_id,balance) VALUES (?,0)";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (Exception e) { e.printStackTrace(); }
    }

    public double getBalance(int userId) {
        try (Connection conn = Database.getConnection()) {
            String q = "SELECT balance FROM accounts WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getDouble("balance");
        } catch (Exception e) { e.printStackTrace(); }
        return 0;
    }

    public void deposit(int userId, double amount) {
        try (Connection conn = Database.getConnection()) {

            String update = "UPDATE accounts SET balance = balance + ? WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(update);
            ps.setDouble(1, amount);
            ps.setInt(2, userId);
            ps.executeUpdate();

            addTransaction(userId, "DEPOSIT", amount);

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void withdraw(int userId, double amount) {
        double bal = getBalance(userId);
        if (bal < amount) {
            System.out.println("Insufficient balance!");
            return;
        }

        try (Connection conn = Database.getConnection()) {

            String update = "UPDATE accounts SET balance = balance - ? WHERE user_id=?";
            PreparedStatement ps = conn.prepareStatement(update);
            ps.setDouble(1, amount);
            ps.setInt(2, userId);
            ps.executeUpdate();

            addTransaction(userId, "WITHDRAW", amount);

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void addTransaction(int userId, String type, double amount) {
        try (Connection conn = Database.getConnection()) {

            String getAcc = "SELECT id FROM accounts WHERE user_id=?";
            PreparedStatement psAcc = conn.prepareStatement(getAcc);
            psAcc.setInt(1, userId);
            ResultSet rs = psAcc.executeQuery();
            rs.next();

            int accountId = rs.getInt("id");

            String q = "INSERT INTO transactions(account_id, type, amount) VALUES (?,?,?)";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setInt(1, accountId);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.executeUpdate();

        } catch (Exception e) { e.printStackTrace(); }
    }

    public void showTransactions(int userId) {
        try (Connection conn = Database.getConnection()) {

            String getAcc = "SELECT id FROM accounts WHERE user_id=?";
            PreparedStatement psAcc = conn.prepareStatement(getAcc);
            psAcc.setInt(1, userId);
            ResultSet rsAcc = psAcc.executeQuery();
            rsAcc.next();
            int accountId = rsAcc.getInt("id");

            String q = "SELECT * FROM transactions WHERE account_id=? ORDER BY date DESC";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setInt(1, accountId);
            ResultSet rs = ps.executeQuery();

            System.out.println("---- Transaction History ----");
            while (rs.next()) {
                System.out.println(rs.getString("type") + " | " +
                        rs.getDouble("amount") + " | " +
                        rs.getString("date"));
            }

        } catch (Exception e) { e.printStackTrace(); }
    }
}
