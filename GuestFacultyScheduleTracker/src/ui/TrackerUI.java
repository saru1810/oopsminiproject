package ui;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
import database.DBConnection;

public class TrackerUI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection conn = DBConnection.getConnection();

        while (true) {
            System.out.println("\n=== Guest Faculty Schedule Tracker ===");
            System.out.println("1. Add Faculty");
            System.out.println("2. View Faculty");
            System.out.println("3. Add Schedule");
            System.out.println("4. View Schedule");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            try {
                if (choice == 1) {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();

                    PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO faculty (name, department, contact, specialization) VALUES (?, ?, ?, ?)");
                    ps.setString(1, name);
                    ps.setString(2, dept);
                    ps.setString(3, contact);
                    ps.setString(4, spec);
                    ps.executeUpdate();
                    System.out.println("✅ Faculty added successfully!");

                } else if (choice == 2) {
                    ResultSet rs = conn.prepareStatement("SELECT * FROM faculty").executeQuery();
                    System.out.println("\n--- Faculty List ---");
                    while (rs.next()) {
                        System.out.println(rs.getInt("faculty_id") + " | " +
                                           rs.getString("name") + " | " +
                                           rs.getString("department"));
                    }

                } else if (choice == 3) {
                    System.out.print("Enter Faculty ID: ");
                    int fid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Enter Time Slot: ");
                    String slot = sc.nextLine();
                    System.out.print("Enter Subject: ");
                    String subject = sc.nextLine();
                    System.out.print("Enter Venue: ");
                    String venue = sc.nextLine();

                    PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO schedule (faculty_id, date, time_slot, subject, venue) VALUES (?, ?, ?, ?, ?)");
                    ps.setInt(1, fid);
                    ps.setString(2, date);
                    ps.setString(3, slot);
                    ps.setString(4, subject);
                    ps.setString(5, venue);
                    ps.executeUpdate();
                    System.out.println("✅ Schedule added successfully!");

                } else if (choice == 4) {
                    ResultSet rs = conn.prepareStatement(
                        "SELECT f.name, s.date, s.time_slot, s.subject, s.venue " +
                        "FROM schedule s JOIN faculty f ON s.faculty_id = f.faculty_id").executeQuery();
                    System.out.println("\n--- Faculty Schedule ---");
                    while (rs.next()) {
                        System.out.println(rs.getString("name") + " | " +
                                           rs.getString("date") + " | " +
                                           rs.getString("time_slot") + " | " +
                                           rs.getString("subject") + " | " +
                                           rs.getString("venue"));
                    }

                } else if (choice == 5) {
                    System.out.println("👋 Exiting...");
                    break;
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sc.close();
    }
}
