import java.sql.*;
public class DBConnection {
    private static final String URL =
            "jdbc:sqlserver://localhost\\SQLEXPRESS;"
                    + "databaseName=LibraryDB;"
                    + "integratedSecurity=true;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true";

    public static Connection getConnection(){
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
