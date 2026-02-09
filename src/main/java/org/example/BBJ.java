package org.example;



import java.sql.*;

public class BBJ
{
    public static void main(String[] args)
    {
        try
        {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/db", "root", "1234");
            System.out.println("Connection Established.");
            String q1="INSERT INTO product (pno, pname, price) VALUES (201,'Scissor',40)";
            Statement st = con.createStatement();
            st.addBatch(q1);
            st.executeBatch();
            con.close();
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}