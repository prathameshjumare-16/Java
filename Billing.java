package hospital;

import java.sql.*;
import java.util.Scanner;

public class Billing {

    Connection con;
    Scanner sc;

    public Billing(Connection con, Scanner sc) {
        this.con = con;
        this.sc = sc;
    }

    // GENERATE BILL
    public void insert() {

        System.out.println("Enter Patient ID:");
        int pid = sc.nextInt();

        System.out.println("Enter Appointment ID:");
        int aid = sc.nextInt();

        System.out.println("Enter Medical Charges:");
        double medical = sc.nextDouble();

        String sql1 = "SELECT d.Consultation_fees FROM Doctor d " +
                      "JOIN Appointment a ON d.D_id=a.D_id " +
                      "WHERE a.A_id=? AND a.P_id=? " +
                      "AND a.Appointment_Status <> 'Cancelled'";

        try {
            PreparedStatement ps1 = con.prepareStatement(sql1);

            ps1.setInt(1, aid);
            ps1.setInt(2, pid);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                double consultation = rs.getDouble("Consultation_fees");
                double total = consultation + medical;

                String sql2 = "INSERT INTO Billing(P_id,A_id,Consultation_fees,Medical_charges,Total_Amount,Bill_date) VALUES(?,?,?,?,?,CURRENT_DATE())";

                PreparedStatement ps2 = con.prepareStatement(sql2);

                ps2.setInt(1, pid);
                ps2.setInt(2, aid);
                ps2.setDouble(3, consultation);
                ps2.setDouble(4, medical);
                ps2.setDouble(5, total);

                ps2.executeUpdate();

                System.out.println("Bill Generated Successfully!");
                System.out.println("Consultation Fees: " + consultation);
                System.out.println("Medical Charges: " + medical);
                System.out.println("Total Amount: " + total);

                ps2.close();

            } else {
                System.out.println("Invalid Patient ID or Appointment ID!");
            }

            rs.close();
            ps1.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    // DISPLAY BILL
    public void display() {

        String sql = "SELECT * FROM Billing";

        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                System.out.println("Bill ID: " + rs.getInt("B_id"));
                System.out.println("Patient ID: " + rs.getInt("P_id"));
                System.out.println("Appointment ID: " + rs.getInt("A_id"));
                System.out.println("Consultation Fees: " + rs.getDouble("Consultation_fees"));
                System.out.println("Medical Charges: " + rs.getDouble("Medical_charges"));
                System.out.println("Total Amount: " + rs.getDouble("Total_Amount"));
                System.out.println("Bill Date: " + rs.getDate("Bill_date"));

                System.out.println("----------------------------");
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}