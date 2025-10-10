package Practice_set_of_Jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Ex4UpdationThroughtJava {
    public static void main(String[] args) throws ClassNotFoundException  {

        String url = "jdbc:mysql://localhost:3306/college";
        String password = "Oza@mrunali04";
        String username = "root";
        String query = "Update Student\n"+
                "Set Marks = 55 ,city = 'Delhi'\n  "  +
                "where rollno  = 102;";


        /*
        Drivers are loaded:-
         */
        try{
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver loaded successfully!!!");
        }catch (ClassNotFoundException e ) {
            System.out.println(e.getMessage());
        }
        /*
        connection established here:-
         */
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("Connection established Successfully!!");
            Statement stmt = connection.createStatement();
            int rowsAffected = stmt.executeUpdate(query); // this variable is created so that we can know how many rows are affected
            if (rowsAffected > 0) {
                System.out.println("Updation Successfull. " + rowsAffected + " row(s) affected. ");
            } else {
                System.out.println("Updation failed:(");
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }



       /*

        }finally {

            try {
            if (stmt != null)
                stmt.close();
            if (connection != null)
                connection.close();
            System.out.println("Connection closed successfully!");
        } catch (SQLException e) {
            System.out.println("Error while closing: " + e.getMessage());
        } */




    }


}
