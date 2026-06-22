

import java.sql.*;


public class deletedata {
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
                "Delete from student WHERE marks=?"   
            );
            
            ps.setInt(1,92);
            ps.executeUpdate();

            
            System.out.println("record deleted");



            con.close();
            ps.close();


        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}


