import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentManager manager = new StudentManager();

        int choice;

        do {

            System.out.println("\n========== STUDENT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Average Marks");
            System.out.println("7. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department : ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Age : ");
                    int age = sc.nextInt();

                    System.out.print("Enter Marks : ");
                    double marks = sc.nextDouble();

                    Student student = new Student(id, name, dept, age, marks);

                    manager.addStudent(student);

                    break;

                case 2:

                    manager.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID : ");

                    id = sc.nextInt();

                    student = manager.searchStudent(id);

                    if (student != null)
                        student.displayStudent();
                    else
                        System.out.println("Student Not Found.");

                    break;

                case 4:

                    System.out.print("Enter Student ID : ");

                    id = sc.nextInt();

                    student = manager.searchStudent(id);

                    if (student != null) {

                        System.out.print("Enter New Marks : ");

                        double newMarks = sc.nextDouble();

                        student.setMarks(newMarks);

                        System.out.println("Marks Updated Successfully.");

                    } else {

                        System.out.println("Student Not Found.");
                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID : ");

                    id = sc.nextInt();

                    if (manager.deleteStudent(id))
                        System.out.println("Student Deleted Successfully.");
                    else
                        System.out.println("Student Not Found.");

                    break;

                case 6:

                    manager.calculateAverage();

                    break;

                case 7:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}