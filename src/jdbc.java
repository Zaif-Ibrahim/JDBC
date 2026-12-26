import java.sql.*;
import java.util.Scanner;

public class jdbc {
    public static void main(String[] args) {
        String url = "jdbc:mysql://127.0.0.1:3306/StudentDB";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);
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
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();

            int choice;
            do
            {
                System.out.println("\n1. Insert");
                System.out.println("2. Display");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();
                if (choice == 1)
                {
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    System.out.print("Enter marks: ");
                    double marks = sc.nextDouble();

                    String query = "INSERT INTO students(name,age,marks)Values(?,?,?)";
                    PreparedStatement ps = connection.prepareStatement(query);

                    ps.setString(1,name);
                    ps.setInt(2,age);
                    ps.setDouble(3,marks);

                    int rowsAffected= ps.executeUpdate();

                    if(rowsAffected>0)
                    {
                        System.out.println("Inserted Successfully");
                    }
                    else
                    {
                        System.out.println("Insertion Failed");
                    }
                    ps.close();
                }

                else if (choice == 2)
                {
                    String query = "SELECT * FROM students";
                    ResultSet resultSet = statement.executeQuery(query);
                    while (resultSet.next())
                    {
                        int id = resultSet.getInt("id");
                        String name = resultSet.getString("name");
                        int age = resultSet.getInt("age");
                        double marks = resultSet.getDouble("marks");

                        System.out.println("ID: " + id);
                        System.out.println("NAME: " + name);
                        System.out.println("AGE: " + age);
                        System.out.println("MARKS: " + marks);
                    }
                    resultSet.close();
                }

                else if (choice == 3)
                {
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter new marks: ");
                    double marks = sc.nextDouble();
                    String query = "UPDATE students SET marks = ? WHERE id = ?";
                    PreparedStatement ps = connection.prepareStatement(query);
                    ps.setDouble(1, marks);
                    ps.setInt(2, id);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0)
                    {
                        System.out.println("Data Updated Successfully!");
                    } else
                    {
                        System.out.println("Data Not Updated!");
                    }
                    ps.close();
                }
                else if(choice == 4)
                {
                    System.out.print("Enter student ID: ");
                    int id = sc.nextInt();

                    String query = "DELETE FROM students where id=?";
                    PreparedStatement ps = connection.prepareStatement(query);

                    ps.setInt(1,id);
                    int rowsAffected = ps.executeUpdate();
                    if (rowsAffected > 0)
                    {
                        System.out.println("Data Deleted Successfully!");
                    } else
                    {
                        System.out.println("Data Not Deleted!");
                    }
                    ps.close();
                }
            }while(choice!=5);
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
