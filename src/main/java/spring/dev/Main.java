package spring.dev;

import java.util.Scanner;
import spring.dev.StudentManagement;
public class Main {
    static void main() {
        StudentManagement studentManagement = new StudentManagement();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. View all students");
            System.out.println("2. Add student");
            System.out.println("3. Delete student");
            System.out.println("4. Update student");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    studentManagement.viewAllStudents();
                    break;
                case 2:
                    System.out.println("Enter student id:");
                    int id = sc.nextInt();
                    if (studentManagement.getStudent(id) != null) {
                        System.out.println("Student id: " + id + "already exists!");
                        break;
                    }


                    System.out.println("Enter student name:");
                    String name = sc.next();
                    System.out.println("Enter student age:");
                    int age = sc.nextInt();
                    System.out.println("Enter student grade:");
                    int grade = sc.nextInt();

                    studentManagement.addStudent(new Student(id, name, age, grade));

                    break;

                case 3:
                    System.out.println("Enter student id:");
                    int idDelete = sc.nextInt();

                    studentManagement.removeStudent(idDelete);

                    break;

                case 4:
                    System.out.println("student id:");

                    int idUpdate = sc.nextInt();
                    System.out.println("Update student name:");
                    String updateName = sc.next();
                    System.out.println("Update student age:");
                    int updateAge = sc.nextInt();
                    System.out.println("Update student grade:");
                    int updateGrade = sc.nextInt();
                    studentManagement.updateStudent(idUpdate, updateName, updateAge, updateGrade);
                    break;

                case 5:
                    System.out.println("Exiting......");
                    sc.close();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        }
    }
}
