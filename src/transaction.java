import java.sql.*;
import java.util.Scanner;

public class transaction {

    private static final String url = "jdbc:mysql://127.0.0.1:3306/BANK";
    private static final String user = "root";
    private static final String password = "root";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try
        {
            Connection con = DriverManager.getConnection(url,user,password);
            con.setAutoCommit(false);

            String debit_query = "UPDATE practice SET BALANCE = BALANCE - ? WHERE ACCOUNT_NUMBER = ?";
            String credit_query = "UPDATE practice SET BALANCE = BALANCE + ? WHERE ACCOUNT_NUMBER = ?";

            PreparedStatement dps = con.prepareStatement(debit_query);
            PreparedStatement cps = con.prepareStatement(credit_query);
            System.out.println("Enter Acount No: ");

            int acc_no = sc.nextInt();

            System.out.println("Enter Amount: ");
            int amount = sc.nextInt();


            dps.setInt(1,amount);
            dps.setInt(2,acc_no);

            cps.setInt(1,amount);
            cps.setInt(2,102);


            if(isSufficient(con,acc_no,amount))
            {
                dps.executeUpdate();
                cps.executeUpdate();
                con.commit();
                System.out.println("TRANSACTION SUCCESSFUL");
            }
            else
            {
                con.rollback();
                System.out.println("TRANSACTION FAILED");
            }


        }
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
    }
    static boolean isSufficient(Connection con,int account_number,int amount)
    {
        try {
            String query = "SELECT BALANCE FROM PRACTICE WHERE account_number = ?";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1, account_number);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int current_balance = resultSet.getInt("balance");
                if (amount > current_balance) {
                    return false;
                } else {
                    return true;
                }
            }
        }
        catch (SQLException e)
        {
            System.out.println(e.getMessage());
        }
        return false;
    }
}
