
import java.sql.*;

public class Authservices {

    public boolean register(String username, String password) {
        try (Connection conn = Database.getConnection()) {
            String q = "INSERT INTO users(username, password) VALUES (?,?)";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Username already exists!");
            return false;
        }
    }

    public int login(String username, String password) {
        try (Connection conn = Database.getConnection()) {
            String q = "SELECT id FROM users WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(q);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) return rs.getInt("id");
        } catch (Exception e) { e.printStackTrace(); }
        return -1;
    }
}
