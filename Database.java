import java.sql.*;

public class Database {

    private static String Url = "jdbc:mysql://localhost:3306/banking?useSSL=false&serverTimezone=UTC";
    private static String User = "root";
    private static String Password = "";

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(Url, User, Password);
    }
}
