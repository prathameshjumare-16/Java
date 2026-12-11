package hospital;

import java.sql.*;
import java.util.Scanner;

public class Hospital {

    public static Connection con;
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/Hospital";
        String username = "root";
        String password = "Pratham@16";

        try {
            
            con = DriverManager.getConnection(
                url, username, password
            );
            System.out.println("Connected Successfully!");

            Patient p = new Patient(con, sc);
            Doctor d = new Doctor(con, sc);
            Appointment a = new Appointment(con, sc);
            Billing b = new Billing(con, sc);

            int choice;

            do {
                System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
                System.out.println("1. Patient Management");
                System.out.println("2. Doctor Management");
                System.out.println("3. Appointment Management");
                System.out.println("4. Billing Management");
                System.out.println("5. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("1.Insert  2.Display  3.Search  4.Update  5.Delete");
                        int pc = sc.nextInt();

                        switch (pc) {
                            case 1: p.insert(); break;
                            case 2: p.display(); break;
                            case 3: p.search(); break;
                            case 4: p.update(); break;
                            case 5: p.delete(); break;
                            default: System.out.println("Invalid Choice");
                        }
                        break;

                    case 2:
                        System.out.println("1.Insert  2.Display  3.Search by Specialization  4.Update  5.Delete");
                        int dc = sc.nextInt();

                        switch (dc) {
                            case 1: d.insert(); break;
                            case 2: d.display(); break;
                            case 3: d.search(); break;
                            case 4: d.update(); break;
                            case 5: d.delete(); break;
                            default: System.out.println("Invalid Choice");
                        }
                        break;

                    case 3:
                        System.out.println("1.Book  2.Display  3.Update  4.Cancel");
                        int ac = sc.nextInt();

                        switch (ac) {
                            case 1: a.insert(); break;
                            case 2: a.display(); break;
                            case 3: a.update(); break;
                            case 4: a.delete(); break;
                            default: System.out.println("Invalid Choice");
                        }
                        break;

                    case 4:
                        System.out.println("1.Generate Bill  2.Display Bills");
                        int bc = sc.nextInt();

                        switch (bc) {
                            case 1: b.insert(); break;
                            case 2: b.display(); break;
                            default: System.out.println("Invalid Choice");
                        }
                        break;

                    case 5:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 5);

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}