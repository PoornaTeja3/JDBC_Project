package Teja;

import java.sql.*;

public class JDBC_ex {

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employee_db",
                    "root",
                    "MySQL@Teja#2002"
            );

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM employee");

            while (rs.next()) {
                System.out.println(rs.getInt("Emp_ID") + " " + rs.getString("Name"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}