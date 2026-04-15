import java.sql.*;

public class DBConnection {
    static final String URL = "jdbc:mysql://localhost:3306/testdb";
    static final String USER = "root";
    static final String PASS = "root"; // your password

    public static Connection getConnection() throws Exception {

        // 🔥 ADD THIS LINE (VERY IMPORTANT)
        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(URL, USER, PASS);
    }
}