package Practice_set_of_Jdbc;
import  java.sql.*;

public class Ex2InsertDataThroughJava {
    public static void main(String[] args) throws ClassNotFoundException  {

        String url = "jdbc:mysql://localhost:3306/college";
        String password = "Oza@mrunali04";
        String username = "root";
        String query = "INSERT INTO STUDENT(rollno, name,marks,city ) Values(107,'Mrunali', 98, 'Ahilyanagr');";
        /*
        Drivers are loaded:-
         */
        try{
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver loaded successfully!!!");

        }catch (ClassNotFoundException e ){
            System.out.println(e.getMessage());

        }
        /*
        connection established here:-
         */

        try {
            Connection connection = DriverManager.getConnection(url,username, password);
            System.out.println("Connection established Successfully!!");
            Statement stmt = connection.createStatement();
            int rowsAffected = stmt.executeUpdate(query); // this variable is created so that we can know how many rows are affected
            if (rowsAffected>0){
                System.out.println("Insertion Successfull. " + rowsAffected + " row(s) affected. " );
            }else {
                System.out.println("Insertion failed:(");
            }
            stmt.close();;
            connection.close();
            System.out.println();
            System.out.println("Connection closed Successfully");

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }


    }
}
