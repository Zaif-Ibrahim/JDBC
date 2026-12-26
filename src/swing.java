import javax.swing.*;

import java.awt.*;

import java.sql.*;

public class swing extends JFrame {

    JTextField patient, department, visitDate, visitTime, clinicRoom;

    JButton schedule, reset;

    String url = "jdbc:mysql://127.0.0.1:3306/HospitalDB";

    String username = "root";

    String password = "root";

    swing() {

        setTitle("Appointment Schedule");

        setSize(1180, 520);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        getContentPane().setBackground(new Color(245, 247, 252));

        JLabel heading = new JLabel("🗓  Appointment Schedule");

        heading.setBounds(25, 65, 1125, 58);

        heading.setOpaque(true);

        heading.setBackground(new Color(30, 65, 170));

        heading.setForeground(Color.WHITE);

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        add(heading);

        JLabel l1 = new JLabel("Patient");

        l1.setBounds(40, 145, 220, 40);

        l1.setFont(new Font("Arial", Font.PLAIN, 22));

        add(l1);

        patient = new JTextField();

        patient.setBounds(285, 140, 410, 50);

        patient.setFont(new Font("Arial", Font.PLAIN, 21));

        add(patient);

        JLabel l2 = new JLabel("Department:");

        l2.setBounds(40, 200, 220, 40);

        l2.setFont(new Font("Arial", Font.PLAIN, 22));

        add(l2);

        department = new JTextField("Cardiology");

        department.setBounds(285, 198, 410, 50);

        department.setFont(new Font("Arial", Font.PLAIN, 21));

        add(department);

        JLabel l3 = new JLabel("Visit Date:");

        l3.setBounds(40, 260, 220, 40);

        l3.setFont(new Font("Arial", Font.PLAIN, 22));

        add(l3);

        visitDate = new JTextField("04-12-2026");

        visitDate.setBounds(285, 255, 410, 50);

        visitDate.setFont(new Font("Arial", Font.PLAIN, 21));

        add(visitDate);

        JLabel l4 = new JLabel("Visit Time:");

        l4.setBounds(40, 315, 220, 40);

        l4.setFont(new Font("Arial", Font.PLAIN, 22));

        add(l4);

        visitTime = new JTextField("10:30 AM");

        visitTime.setBounds(285, 312, 410, 50);

        visitTime.setFont(new Font("Arial", Font.PLAIN, 21));

        add(visitTime);

        JLabel l5 = new JLabel("Clinic Room:");

        l5.setBounds(40, 375, 220, 40);

        l5.setFont(new Font("Arial", Font.PLAIN, 22));

        add(l5);

        clinicRoom = new JTextField("OPD-204");

        clinicRoom.setBounds(285, 370, 410, 50);

        clinicRoom.setFont(new Font("Arial", Font.PLAIN, 21));

        add(clinicRoom);

        JPanel calendar = new JPanel(null);

        calendar.setBounds(780, 165, 190, 190);

        calendar.setBackground(Color.WHITE);

        calendar.setBorder(

                BorderFactory.createLineBorder(new Color(120, 175, 235), 3)

        );

        add(calendar);

        JLabel month = new JLabel("DEC 2026", SwingConstants.CENTER);

        month.setBounds(0, 0, 190, 48);

        month.setOpaque(true);

        month.setBackground(new Color(40, 100, 235));

        month.setForeground(Color.WHITE);

        month.setFont(new Font("Arial", Font.BOLD, 21));

        calendar.add(month);

        JLabel day = new JLabel("04", SwingConstants.CENTER);

        day.setBounds(0, 65, 190, 85);

        day.setForeground(new Color(30, 65, 150));

        day.setFont(new Font("Arial", Font.BOLD, 48));

        calendar.add(day);

        schedule = new JButton("✓ Schedule");

        schedule.setBounds(725, 400, 215, 65);

        schedule.setBackground(new Color(35, 80, 215));

        schedule.setForeground(Color.WHITE);

        schedule.setFont(new Font("Arial", Font.BOLD, 23));

        schedule.setFocusPainted(false);

        add(schedule);

        reset = new JButton("↻ Reset");

        reset.setBounds(955, 400, 180, 65);

        reset.setBackground(new Color(220, 35, 45));

        reset.setForeground(Color.WHITE);

        reset.setFont(new Font("Arial", Font.BOLD, 23));

        reset.setFocusPainted(false);

        add(reset);

        schedule.addActionListener(e -> insertData());

        reset.addActionListener(e -> {

            patient.setText("");

            department.setText("");

            visitDate.setText("");

            visitTime.setText("");

            clinicRoom.setText("");

        });

        setLocationRelativeTo(null);

        setVisible(true);

    }

    void insertData() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection =

                    DriverManager.getConnection(url, username, password);

            String query = "INSERT INTO Appointments " +

                    "(patient_name, department, visit_date, visit_time, clinic_room) " +

                    "VALUES (?, ?, STR_TO_DATE(?, '%d-%m-%Y'), " +

                    "STR_TO_DATE(?, '%h:%i %p'), ?)";

            PreparedStatement preparedStatement =

                    connection.prepareStatement(query);

            preparedStatement.setString(1, patient.getText());

            preparedStatement.setString(2, department.getText());

            preparedStatement.setString(3, visitDate.getText());

            preparedStatement.setString(4, visitTime.getText());

            preparedStatement.setString(5, clinicRoom.getText());

            int rowsAffected = preparedStatement.executeUpdate();

            if (rowsAffected > 0) {

                JOptionPane.showMessageDialog(this,

                        "Appointment Scheduled Successfully!");

                displayData(connection);

            } else {

                JOptionPane.showMessageDialog(this,

                        "Data Not Inserted!");

            }

            preparedStatement.close();

            connection.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

            JOptionPane.showMessageDialog(this, e.getMessage());

        }

    }

    void displayData(Connection connection) {

        try {

            Statement statement = connection.createStatement();

            String query = "SELECT * FROM Appointments";

            ResultSet resultSet = statement.executeQuery(query);

            System.out.println("----- APPOINTMENT RECORDS -----");

            while (resultSet.next()) {

                int id = resultSet.getInt("appointment_id");

                String name = resultSet.getString("patient_name");

                String dept = resultSet.getString("department");

                String date = resultSet.getString("visit_date");

                String time = resultSet.getString("visit_time");

                String room = resultSet.getString("clinic_room");

                System.out.println("ID: " + id);

                System.out.println("NAME: " + name);

                System.out.println("DEPARTMENT: " + dept);

                System.out.println("DATE: " + date);

                System.out.println("TIME: " + time);

                System.out.println("ROOM: " + room);

                System.out.println("------------------------------");

            }

            resultSet.close();

            statement.close();

        } catch (SQLException e) {

            System.out.println(e.getMessage());

        }

    }

    public static void main(String[] args) {

        new swing();

    }

}
