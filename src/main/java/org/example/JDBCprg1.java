package org.example;

import java.sql.*;

public class JDBCprg1 {
    public static void main(String[] args) {

        try {
            // Load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/college",
                    "root",
                    "1234"
            );

            // INSERT
            PreparedStatement ps1 =
                    con.prepareStatement("INSERT INTO student(name, marks) VALUES (?, ?)");
            ps1.setString(1, "Aman");
            ps1.setInt(2, 80);
            ps1.executeUpdate();

            // READ
            ResultSet rs =
                    con.createStatement().executeQuery("SELECT * FROM student");
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " +
                        rs.getString(2) + " " +
                        rs.getInt(3));
            }

            // UPDATE
            PreparedStatement ps2 =
                    con.prepareStatement("UPDATE student SET marks=? WHERE id=?");
            ps2.setInt(1, 90);
            ps2.setInt(2, 1);
            ps2.executeUpdate();

            // DELETE
            PreparedStatement ps3 =
                    con.prepareStatement("DELETE FROM student WHERE id=?");
            ps3.setInt(1, 2);
            ps3.executeUpdate();

            con.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
