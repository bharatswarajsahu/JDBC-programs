package org.example;
import java.sql.*;
import java.util.Scanner;

public class proc_update
{

    static final String url = "jdbc:mysql://localhost:3306/bharatswaraj";
    static final String username = "root";
    static final String pass = "1234";

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,username,pass);

            CallableStatement cs = con.prepareCall("{CALL update_balance(?,?)}");

            System.out.print("Enter Account Number to Update: ");
            int acc_number = sc.nextInt();

            System.out.print("Enter New Balance: ");
            double new_balance = sc.nextDouble();
            cs.setInt(1, acc_number);
            cs.setDouble(2, new_balance);

            int rows = cs.executeUpdate();

            if (rows > 0) {
                System.out.println("Balance updated successfully");
            } else {
                System.out.println("Account not found");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}