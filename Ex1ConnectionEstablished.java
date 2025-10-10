package Practice_set_of_Jdbc;
import  java.sql.*;

public class Ex1ConnectionEstablished {
    public static void main(String[] args) throws ClassNotFoundException  {

        String url = "jdbc:mysql://localhost:3306/college";
        String password = "Oza@mrunali04";
        String username = "root";
        String query = "Select * from student;";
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
            Connection connection = DriverManager.getConnection(null,username, password);
            System.out.println("Connection established Successfully!!");
            Statement stml = connection.createStatement();
            ResultSet rs = stml.executeQuery(query);
            while (rs.next()){
                int rollno = rs.getInt("rollno");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");
                String city = rs.getString("city");
                System.out.println("------------------------------------------------------");


                System.out.println("Roll No.: " + rollno);
                System.out.println("Name: " + name );
                System.out.println("Marks: " + marks);
                System.out.println("Location: " + city);

            }
            rs.close();
            stml.close();;
            connection.close();
            System.out.println();
            System.out.println("Connection closed Successfully");

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }


    }
}
