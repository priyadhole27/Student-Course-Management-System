import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/student_course_db";
    private static final String USER = "root"; // replace if different
    private static final String PASSWORD = System.getenv("DB_PASSWORD"); // get from environment variable

    public static Connection getConnection() {
        Connection connection = null;
        try {
            // If no environment variable set, use default for development
            String password = (PASSWORD != null) ? PASSWORD : "root123";
            connection = DriverManager.getConnection(URL, USER, password);
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
        return connection;
    }
}