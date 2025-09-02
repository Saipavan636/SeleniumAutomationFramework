package SQLQueryDemo;

import org.openqa.selenium.WebDriver;
import java.sql.*;

public class Sqlquery {
    public static void main(String[] args) {
        // --- 1. Launch browser using Selenium ---
       
        WebDriver driver = null;
        // driver.get("https://example.com");

        // --- 2. Connect to Database ---
        String jdbcUrl = "jdbc:mysql://eseye-qan-db-master.c1yxfwrcsvec.eu-west-1.rds.amazonaws.com:3306/oncilla";
        String username = "master";
        String password = "2X4XCy4Ef%Q6";

        try {
            Connection connection = DriverManager.getConnection(jdbcUrl, username, password);

            // --- 3. Run SQL Query ---
            String query = "SELECT * FROM portfolio ORDER BY modifiedDate DESC LIMIT 1";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                String userName = resultSet.getString("name");
                System.out.println("User Name: " + userName);
            }

            // --- 4. Close connections ---
            resultSet.close();
            statement.close();
            connection.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // --- 5. Close browser ---
        driver.quit();
    }
}
