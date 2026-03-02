package Teja;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateData_JDBC {

    public static void main(String[] args) {

        try {
            // Step 1: Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Create Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "MySQL@Teja#2002"
            );

            // Step 3: Create Statement
            Statement stmt = con.createStatement();

            // Step 4: Update Query
            String sql = "UPDATE student "
                    + "SET Name = 'Anil', Age = 22 "
                    + "WHERE Student_ID = 101";

            // Step 5: Execute Update
            int rows = stmt.executeUpdate(sql);

            // Step 6: Print result
            System.out.println(rows + " row updated successfully!");

            // Step 7: Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

