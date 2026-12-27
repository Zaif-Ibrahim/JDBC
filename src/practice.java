import java.sql.*;

public class practice {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/PRACTICE";
    private static final String user = "root";
    private static final String password = "root";

    public static void main(String[] args) {
        /*try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            Statement statement = connection.createStatement();
            String query = "SELECT *FROM PRACTICE_DB";
            ResultSet resultSet = statement.executeQuery(query);
            while(resultSet.next())
            {
                int id = resultSet.getInt("ID");
                String name = resultSet.getString("NAME");
                float marks = resultSet.getFloat("MARKS");

                System.out.println("ID: "+id);
                System.out.println("NAME: "+name);
                System.out.println("MARKS: "+marks);
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            Statement statement = connection.createStatement();
            //String query = "INSERT INTO PRACTICE_DB VALUES(110,'HAJRA',500)";
            String query = String.format("INSERT INTO PRACTICE_DB(ID,NAME,MARKS)VALUES(%d,'%s',%f)",111,"SHAYAN",100.00);
            int rowsAffected = statement.executeUpdate(query);
            if(rowsAffected>0)
            {
                System.out.println("INSERTED SUCCESSFULLY");
            }
            else
            {
                System.out.println("INSERTION FAILED");
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }


        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            Statement statement = connection.createStatement();
            String query = "DELETE FROM PRACTICE_DB WHERE ID = 202";
            int rowsAffected = statement.executeUpdate(query);
            if(rowsAffected>0)
            {
                System.out.println("DELETED SUCCESSFULLY");
            }
            else
            {
                System.out.println("DELETION FAILED");
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }
        catch (ClassNotFoundException e)
        {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            Statement statement = connection.createStatement();
            String query = "DELETE FROM PRACTICE_DB WHERE ID = 202";
            int rowsAffected = statement.executeUpdate(query);
            if(rowsAffected>0)
            {
                System.out.println("DELETED SUCCESSFULLY");
            }
            else
            {
                System.out.println("DELETION FAILED");
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }*/

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            Statement statement = connection.createStatement();
            String query = String.format("UPDATE PRACTICE_DB SET MARKS = %f WHERE ID = %d",300.0,110);
            int rowsAffected = statement.executeUpdate(query);
            if(rowsAffected>0)
            {
                System.out.println("UPDATED SUCCESSFULLY");
            }
            else
            {
                System.out.println("UPDATE FAILED");
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }





    }
}
