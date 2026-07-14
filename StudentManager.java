
    import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {

        students.add(student);
        System.out.println("Student Added Successfully.");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Students Found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    // Search Student
    public Student searchStudent(int id) {

        for (Student student : students) {

            if (student.getId() == id)
                return student;
        }

        return null;
    }

    // Delete Student
    public boolean deleteStudent(int id) {

        Student student = searchStudent(id);

        if (student != null) {

            students.remove(student);
            return true;
        }

        return false;
    }

    // Average Marks
    public void calculateAverage() {

        if (students.isEmpty()) {

            System.out.println("No Students Available.");
            return;
        }

        double total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        System.out.println("Average Marks : " + (total / students.size()));
    }
}
    

