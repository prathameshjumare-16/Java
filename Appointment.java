package hospital;

import java.sql.*;
import java.util.Scanner;

public class Appointment {

    Connection con;
    Scanner sc;

    public Appointment(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    // BOOK APPOINTMENT
    public void insert() {

        System.out.println("Enter Patient ID:");
        int pid = sc.nextInt();

        System.out.println("Enter Doctor ID:");
        int did = sc.nextInt();

        System.out.println("Enter Appointment Date (yyyy-mm-dd):");
        String date = sc.next();

        System.out.println("Enter Appointment Time (HH:mm:ss):");
        String time = sc.next();

        System.out.println("Enter Appointment Status:");
        String status = sc.next();

        String sql = "INSERT INTO Appointment(P_id,D_id,Appointment_Date,Appointment_time,Appointment_Status) VALUES(?,?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, pid);
            ps.setInt(2, did);
            ps.setDate(3, Date.valueOf(date));
            ps.setTime(4, Time.valueOf(time));
            ps.setString(5, status);

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DISPLAY APPOINTMENTS
    public void display() {

        String sql = "SELECT * FROM Appointment";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("A_id") + "  " +
                    rs.getInt("P_id") + "  " +
                    rs.getInt("D_id") + "  " +
                    rs.getDate("Appointment_Date") + "  " +
                    rs.getTime("Appointment_time") + "  " +
                    rs.getString("Appointment_Status")
                );
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // UPDATE APPOINTMENT
    public void update() {

        System.out.println("Enter Appointment ID:");
        int id = sc.nextInt();

        System.out.println("Enter New Date (yyyy-mm-dd):");
        String date = sc.next();

        System.out.println("Enter New Time (HH:mm:ss):");
        String time = sc.next();

        System.out.println("Enter New Status:");
        String status = sc.next();

        String sql = "UPDATE Appointment SET Appointment_Date=?,Appointment_time=?,Appointment_Status=? WHERE A_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(date));
            ps.setTime(2, Time.valueOf(time));
            ps.setString(3, status);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Appointment Updated Successfully!");
            else
                System.out.println("Appointment Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // CANCEL APPOINTMENT
    public void delete() {

        System.out.println("Enter Appointment ID:");
        int id = sc.nextInt();

        String sql = "UPDATE Appointment SET Appointment_Status='Cancelled' WHERE A_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Appointment Cancelled Successfully!");
            else
                System.out.println("Appointment Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}