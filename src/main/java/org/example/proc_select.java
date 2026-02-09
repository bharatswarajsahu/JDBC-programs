package org.example;
import java.sql.*;
import java.util.Scanner;
public class proc_select {


    static final String url = "jdbc:mysql://localhost:3306/bharatswaraj";
    static final String username = "root";
    static final String pass = "1234";

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, username, pass);

            CallableStatement cs = con.prepareCall("{ call GET_ACC(?, ?, ?, ?) }");

            System.out.print("Enter the id: ");
            int id = sc.nextInt();
            cs.setInt(1, id);

            cs.registerOutParameter(2, Types.INTEGER);
            cs.registerOutParameter(3, Types.VARCHAR);
            cs.registerOutParameter(4, Types.DOUBLE);

            cs.execute();

            int accNo = cs.getInt(2);
            String name = cs.getString(3);
            double balance = cs.getDouble(4);

            System.out.println("Account Number: " + accNo);
            System.out.println("Name: " + name);
            System.out.println("Balance: " + balance);


        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}