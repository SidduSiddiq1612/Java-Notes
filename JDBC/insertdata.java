package JDBC;

import java.sql.*;


public class insertdata {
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

            //create statement
            // Statement stmt=con.createStatement();
            // String sql= "INSERT INTO student VALUES(5, 'ravi', 92)";
            // System.out.println("record inserted");
            // stmt.executeUpdate(sql);

            PreparedStatement ps=con.prepareStatement(
                "INSERT INTO student VALUES(?, ?, ?)"
            );
            ps.setInt(1,6);
            ps.setString(2,"abhi");
            ps.setInt(3, 67);
            ps.executeUpdate();
            System.out.println("record inserted");



            con.close();
            ps.close();


        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}
