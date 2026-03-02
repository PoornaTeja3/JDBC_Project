package Teja;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable_JDBC {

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

            // Step 4: SQL query to create table
            String sql = "CREATE TABLE IF NOT EXISTS student ("
                    + "Student_ID INT PRIMARY KEY,"
                    + "Name VARCHAR(50),"
                    + "Age INT,"
                    + "Department VARCHAR(30)"
                    + ")";

            // Step 5: Execute SQL query
            stmt.executeUpdate(sql);

            System.out.println("Table created successfully!");

            // Step 6: Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
