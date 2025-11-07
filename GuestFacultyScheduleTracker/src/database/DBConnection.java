package database;



import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                String url = "jdbc:mysql://localhost:3306/guestfacultydb?serverTimezone=UTC";
                String user = "root"; // or root
                String pass = "Saru@2006";
                connection = DriverManager.getConnection(url, user, pass);
                System.out.println("✅ Database Connected Successfully!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return connection;
    }
}
