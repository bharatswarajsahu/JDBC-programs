package org.example;
import java.sql.*;
import java.util.Scanner;

public class proc_insert
{

    static final String url = "jdbc:mysql://localhost:3306/bharatswaraj";
    static final String username = "root";
    static final String pass = "1234";

    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url,username,pass);

            CallableStatement cs = con.prepareCall("{CALL create_acc(?,?,?)}");

            System.out.print("Enter Account Number: ");
            int acc_number = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Balance: ");
            double balance = sc.nextDouble();
            cs.setInt(1, acc_number);
            cs.setString(2, name);
            cs.setDouble(3, balance);

            cs.execute();

            System.out.println("Account created successfully!");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}