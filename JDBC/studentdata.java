package JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentdata {
    public static void main(String[] args) {
        try {
            //load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //get connection
            Connection con=DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb",
                "root",
                "SidduSiddiq@1612"
            );

            //crseate statement
            Statement stmt=con.createStatement();

            //execute query
            ResultSet rs=stmt.executeQuery("select * from student");

            //read data
            while(rs.next()){
                int id=rs.getInt("id");
                String name=rs.getString("name");
                int marks=rs.getInt("marks");
                System.out.println(id +" " +name +" " +marks);

            }

            //close connection
            rs.close();
            stmt.close();
            con.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


