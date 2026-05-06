package airline;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        try {
            // ✅ Load MySQL Driver (IMPORTANT FIX)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Database Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airline_db",
                "root",
                "Ishaan@0404"
            );

            return con;

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}