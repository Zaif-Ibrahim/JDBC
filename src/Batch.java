import java.sql.*;
import java.util.Scanner;

public class Batch {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/PRACTICE";
    private static final String user = "root";
    private static final String password = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        /*try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            Statement statement = connection.createStatement();
            while(true) {
                System.out.println("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("ENTER NAME: ");
                String name = sc.nextLine();
                System.out.println("ENTER MARKS: ");
                Float marks = sc.nextFloat();
                System.out.println("ENTER MORE DATA(Y/N): ");
                String choice = sc.next();
                String query = String.format("INSERT INTO PRACTICE_DB(ID,NAME,MARKS)VALUES(%d,'%s',%f)",id,name,marks);
                statement.addBatch(query);

                if(choice.toUpperCase().equals("N"))
                {
                    break;
                }
            }
            int arr[] = statement.executeBatch();
            for(int i = 0;i<arr.length;i++)
            {
                if(arr[i]==0)
                {
                    System.out.println("Query: " + i + " not executed Successfully!!");
                }
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }*/

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            Connection connection = DriverManager.getConnection(url, user, password);
            String query = String.format("INSERT INTO PRACTICE_DB(ID,NAME,MARKS)VALUES(?,?,?)");
            PreparedStatement ps = connection.prepareStatement(query);
            while(true) {
                System.out.println("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("ENTER NAME: ");
                String name = sc.nextLine();
                System.out.println("ENTER MARKS: ");
                Float marks = sc.nextFloat();
                System.out.println("ENTER MORE DATA(Y/N): ");
                String choice = sc.next();
                ps.setInt(1,id);
                ps.setString(2,name);
                ps.setFloat(3,marks);
                ps.addBatch();

                if(choice.toUpperCase().equals("N"))
                {
                    break;
                }
            }
            int arr[] = ps.executeBatch();
            for(int i = 0;i<arr.length;i++)
            {
                if(arr[i]==0)
                {
                    System.out.println("Query: " + i + " not executed Successfully!!");
                }
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }


    }
}
