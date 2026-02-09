package org.example;

import java.sql.*;
import java.util.Scanner;

 class StudentCRUD {

    static String URL  = "jdbc:mysql://localhost:3306/college";
    static String USER = "root";
    static String PASS = "1234";

    // DB Connection
    static Connection getCon() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Add Student
    static void add() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = getCon();

        PreparedStatement ps =
                con.prepareStatement("INSERT INTO students VALUES(?,?,?)");

        System.out.print("Roll: ");
        ps.setInt(1, sc.nextInt());
        System.out.print("Name: ");
        ps.setString(2, sc.next());
        System.out.print("Marks: ");
        ps.setDouble(3, sc.nextDouble());

        ps.executeUpdate();
        System.out.println("Student Added");

        con.close();
    }

    // Show Students
    static void show() throws Exception {
        Connection con = getCon();
        ResultSet rs =
                con.createStatement().executeQuery("SELECT * FROM students");

        while (rs.next()) {
            System.out.println(
                    rs.getInt(1) + " " +
                            rs.getString(2) + " " +
                            rs.getDouble(3)
            );
        }
        con.close();
    }

    // Update Student
    static void update() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = getCon();

        PreparedStatement ps =
                con.prepareStatement(
                        "UPDATE students SET name=?, marks=? WHERE roll=?");

        System.out.print("Name: ");
        ps.setString(1, sc.next());
        System.out.print("Marks: ");
        ps.setDouble(2, sc.nextDouble());
        System.out.print("Roll: ");
        ps.setInt(3, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Student Updated");

        con.close();
    }

    // Delete Student
    static void delete() throws Exception {
        Scanner sc = new Scanner(System.in);
        Connection con = getCon();

        PreparedStatement ps =
                con.prepareStatement("DELETE FROM students WHERE roll=?");

        System.out.print("Roll: ");
        ps.setInt(1, sc.nextInt());

        ps.executeUpdate();
        System.out.println("Student Deleted");

        con.close();
    }

    // Main Menu
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1 Add  2 Show  3 Update  4 Delete  5 Exit");
            int ch = sc.nextInt();

            if (ch == 1) add();
            else if (ch == 2) show();
            else if (ch == 3) update();
            else if (ch == 4) delete();
            else break;
        }
    }
}
