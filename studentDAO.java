package studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class studentDAO {
    public void addStudent(int rollNumber, String name, String course, int marks) {
        String query = "INSERT INTO Student (roll_number, name, course, marks) VALUES (?, ?, ?, ?)";
        try (Connection conn = dbconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setInt(1, rollNumber);
            ps.setString(2, name);
            ps.setString(3, course);
            ps.setInt(4, marks);
            ps.executeUpdate();
            System.out.println("Student added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    //view all students
    public void viewAllStudents() {
        String query = "SELECT * FROM Student";
        try (Connection conn = dbconnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(query)) {
                System.out.println("\n--- Student List ---");
                while (rs.next()) {
                    System.out.println(rs.getInt("roll_number") + " | " +
                                            rs.getString("name") + " | " +
                                            rs.getString("course") + " | " +
                                            rs.getInt("marks"));
                }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Search student by roll number
    public void searchStudent(int rollNumber) {
        String query = "SELECT * FROM Student WHERE roll_number = ?";
        try (Connection conn = dbconnection.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, rollNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\n--- Student Found ---");
                System.out.println("Roll: " + rs.getInt("roll_number"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Marks: " + rs.getInt("marks"));
            } else {
                System.out.println("Student not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Update only the chosen field
    public void updateStudent(int rollNumber, int choice, String newValue) {
        String query = "";

        switch (choice) {
            case 1: query = "UPDATE Student SET name = ? WHERE roll_number = ?"; break;
            case 2: query = "UPDATE Student SET course = ? WHERE roll_number = ?"; break;
            case 3: query = "UPDATE Student SET marks = ? WHERE roll_number = ?"; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        try (Connection conn = dbconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            // set parameters depending on choice
            if (choice == 3) {
                ps.setInt(1, Integer.parseInt(newValue)); // marks is int
            } else {
                ps.setString(1, newValue); // name/course are strings
            }
            ps.setInt(2, rollNumber);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("No student found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete student by roll number
    public void deleteStudent(int rollNumber) {
        String query = "DELETE FROM Student WHERE roll_number = ?";
        try (Connection conn = dbconnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, rollNumber);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("No student found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}

