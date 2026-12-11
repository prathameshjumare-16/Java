package hospital;

import java.sql.*;
import java.util.Scanner;

public class Doctor {

    Connection con;
    Scanner sc;

    public Doctor(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    // INSERT DOCTOR
    public void insert() {

        System.out.println("Enter Doctor Name:");
        String name = sc.next();

        System.out.println("Enter Specialization:");
        String specialization = sc.next();

        System.out.println("Enter Phone:");
        String phone = sc.next();

        System.out.println("Enter Consultation Fees:");
        double fees = sc.nextDouble();

        String sql = "INSERT INTO Doctor(D_name,Specialization,Phone,Consultation_fees) VALUES(?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setDouble(4, fees);

            ps.executeUpdate();

            System.out.println("Doctor Added Successfully!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DISPLAY DOCTORS
    public void display() {

        String sql = "SELECT * FROM Doctor";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("D_id") + "  " +
                    rs.getString("D_name") + "  " +
                    rs.getString("Specialization") + "  " +
                    rs.getString("Phone") + "  " +
                    rs.getDouble("Consultation_fees")
                );
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // SEARCH BY SPECIALIZATION
    public void search() {

        System.out.println("Enter Specialization:");
        String specialization = sc.next();

        String sql = "SELECT * FROM Doctor WHERE Specialization=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, specialization);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("D_id") + "  " +
                    rs.getString("D_name") + "  " +
                    rs.getString("Specialization") + "  " +
                    rs.getString("Phone") + "  " +
                    rs.getDouble("Consultation_fees")
                );
            }

            if (!found)
                System.out.println("No Doctor Found!");

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // UPDATE DOCTOR
    public void update() {

        System.out.println("Enter Doctor ID:");
        int id = sc.nextInt();

        System.out.println("Enter New Name:");
        String name = sc.next();

        System.out.println("Enter New Specialization:");
        String specialization = sc.next();

        System.out.println("Enter New Phone:");
        String phone = sc.next();

        System.out.println("Enter New Consultation Fees:");
        double fees = sc.nextDouble();

        String sql = "UPDATE Doctor SET D_name=?,Specialization=?,Phone=?,Consultation_fees=? WHERE D_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setDouble(4, fees);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Doctor Updated Successfully!");
            else
                System.out.println("Doctor Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DELETE DOCTOR
    public void delete() {

        System.out.println("Enter Doctor ID:");
        int id = sc.nextInt();

        String sql = "DELETE FROM Doctor WHERE D_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Doctor Deleted Successfully!");
            else
                System.out.println("Doctor Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println("Cannot delete doctor. Check appointment records: " + e.getMessage());
        }
    }
}