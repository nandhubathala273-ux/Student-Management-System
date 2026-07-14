
    public class Student {

    private int id;
    private String name;
    private String department;
    private int age;
    private double marks;

    // Constructor
    public Student(int id, String name, String department, int age, double marks) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.age = age;
        this.marks = marks;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public double getMarks() {
        return marks;
    }

    // Setter
    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Grade
    public String getGrade() {

        if (marks >= 90)
            return "A+";
        else if (marks >= 80)
            return "A";
        else if (marks >= 70)
            return "B";
        else if (marks >= 60)
            return "C";
        else
            return "Fail";
    }

    // Display
    public void displayStudent() {

        System.out.println("---------------------------------");
        System.out.println("Student ID   : " + id);
        System.out.println("Name         : " + name);
        System.out.println("Department   : " + department);
        System.out.println("Age          : " + age);
        System.out.println("Marks        : " + marks);
        System.out.println("Grade        : " + getGrade());
        System.out.println("---------------------------------");
    }
}
    
