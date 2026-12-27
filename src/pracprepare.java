import java.sql.*;

public class pracprepare {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/PRACTICE";
    private static final String user = "root";
    private static final String password = "root";

    public static void main(String[] args) {

        int rowsAffected;
        /*try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "INSERT INTO PRACTICE_DB(ID,NAME,MARKS) VALUES(?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1,112);
            ps.setString(2,"DAKSH");
            ps.setFloat(3,200);
            rowsAffected = ps.executeUpdate();
            ps.setInt(1,102);
            ps.setString(2,"Jiyaad");
            ps.setFloat(3,300);
            rowsAffected = ps.executeUpdate();
            ps.setInt(1,120);
            ps.setString(2,"SOHAIL");
            ps.setFloat(3,300);
            rowsAffected = ps.executeUpdate();
            if(rowsAffected>0)
            {
                System.out.println("INSERTED SUCCESSFULLY");
            }
            else
            {
                System.out.println("INSERTION FAILED");
            }
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }*/

        /*try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "UPDATE PRACTICE_DB SET MARKS = ? WHERE ID = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setFloat(1,1000);
            ps.setInt(2,103);
            rowsAffected = ps.executeUpdate();
            ps.setFloat(1,1000);
            ps.setInt(2,105);
            rowsAffected = ps.executeUpdate();
            if(rowsAffected>0)
            {
                System.out.println("UPDATED SUCCESSFULLY");
            }
            else
            {
                System.out.println("UPDATE FAILED");
            }
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }*/

        /*try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "DELETE FROM PRACTICE_DB WHERE ID = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1,101);
            rowsAffected = ps.executeUpdate();
            ps.setInt(1,112);
            rowsAffected = ps.executeUpdate();
            if(rowsAffected>0)
            {
                System.out.println("DELETED SUCCESSFULLY");
            }
            else
            {
                System.out.println("DELETION FAILED");
            }
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }*/

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection connection = DriverManager.getConnection(url,user,password);
            String query = "SELECT MARKS FROM PRACTICE_DB WHERE ID = ?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1,105);
            ResultSet resultSet = ps.executeQuery();
            while(resultSet.next())
            {
                //int id = resultSet.getInt("ID");
                //String name = resultSet.getString("NAME");
                float marks = resultSet.getFloat("MARKS");

                //System.out.println("ID :" + id);
                //System.out.println("NAME: " + name);
                System.out.println("MARKS: " + marks);
            }
        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
