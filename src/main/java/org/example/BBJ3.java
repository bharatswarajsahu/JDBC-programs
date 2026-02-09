package org.example;



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;


public class BBJ3
{
    public static void main(String[] args) throws Exception
    {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/rs", "root", "1234");
        System.out.println("connection established.");
        String q = "select * from products";
        PreparedStatement ps = con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();
        ResultSetMetaData rsmd =rs.getMetaData();
        int n = rsmd.getColumnCount();
        System.out.println(n);
        for(int i=1;i<=n;i++)
        {
            System.out.println(rsmd.getColumnName(i)+" ");
        }
        while(rs.next())
        {
            System.out.println(rs.getInt("pno")+" "+rs.getString("pname")+" "+rs.getInt("price"));
        }
    }
}