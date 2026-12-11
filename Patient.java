package hospital;

import java.sql.*;
import java.util.Scanner;

public class Patient {

    Connection con;
    Scanner sc;

    public Patient(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    // INSERT PATIENT
    public void insert() {

        try {
        
            System.out.println("Enter Patient Name:");
            String name = sc.next();

            System.out.println("Enter Age:");
            int age = sc.nextInt();

            System.out.println("Enter Phone:");
            String phone = sc.next();

            System.out.println("Enter Address:");
            String address = sc.next();

            String sql = "INSERT INTO Patient(P_name, Age, Phone, Address) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, phone);
            ps.setString(4, address);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Inserted Successfully!");
            }

            ps.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    // DISPLAY PATIENT
    public void display() {

        String sql = "SELECT * FROM Patient";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("P_id") + "  " +
                    rs.getString("P_name") + "  " +
                    rs.getInt("Age") + "  " +
                    rs.getString("Phone") + "  " +
                    rs.getString("Address")
                );
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // SEARCH PATIENT
    public void search() {

        System.out.println("Enter Patient ID:");
        int id = sc.nextInt();

        String sql = "SELECT * FROM Patient WHERE P_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Patient ID: " + rs.getInt("P_id"));
                System.out.println("Name: " + rs.getString("P_name"));
                System.out.println("Age: " + rs.getInt("Age"));
                System.out.println("Phone: " + rs.getString("Phone"));
                System.out.println("Address: " + rs.getString("Address"));
            } else {
                System.out.println("Patient Not Found!");
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // UPDATE PATIENT
    public void update() {

        System.out.println("Enter Patient ID:");
        int id = sc.nextInt();

        System.out.println("Enter New Name:");
        String name = sc.next();

        System.out.println("Enter New Age:");
        int age = sc.nextInt();

        System.out.println("Enter New Phone:");
        String phone = sc.next();

        System.out.println("Enter New Address:");
        String address = sc.next();

        String sql = "UPDATE Patient SET P_name=?,Age=?,Phone=?,Address=? WHERE P_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, phone);
            ps.setString(4, address);
            ps.setInt(5, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Patient Updated Successfully!");
            else
                System.out.println("Patient Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DELETE PATIENT
    public void delete() {

        System.out.println("Enter Patient ID:");
        int id = sc.nextInt();

        String sql = "DELETE FROM Patient WHERE P_id=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Patient Deleted Successfully!");
            else
                System.out.println("Patient Not Found!");

            ps.close();

        } catch (SQLException e) {
            System.out.println("Cannot delete patient. Check foreign key records: " + e.getMessage());
        }
    }
}