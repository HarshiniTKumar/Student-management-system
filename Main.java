package studentmanagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        studentDAO dao = new studentDAO();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by roll no");
            System.out.println("4. Update Name/Course/Marks");
            System.out.println("5. Delete Student information");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();
                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    dao.addStudent(roll, name, course, marks);
                    break;

                case 2:
                    dao.viewAllStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number to search: ");
                    int rollno = sc.nextInt();
                    dao.searchStudent(rollno);
                    break;

                case 4:
                    System.out.print("Enter Roll Number to update: ");
                    int updaterollno = sc.nextInt();
                    System.out.println("What do you want to update?");
                    System.out.println("1. Name");
                    System.out.println("2. Course");
                    System.out.println("3. Marks");
                    int updateChoice = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new value: ");
                    String newValue = sc.nextLine();
                    dao.updateStudent(updaterollno, updateChoice, newValue);
                    break;

                case 5:
                    System.out.print("Enter Roll Number to delete: ");
                    int rollDel = sc.nextInt();
                    dao.deleteStudent(rollDel);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}
