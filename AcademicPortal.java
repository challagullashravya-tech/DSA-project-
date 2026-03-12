import java.util.*;

// Student class
class Student {
    int rollNo;
    String name;
    int marks1, marks2, marks3;
    double average;
    String result;

    Student(int rollNo, String name, int m1, int m2, int m3) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks1 = m1;
        this.marks2 = m2;
        this.marks3 = m3;
        calculateResult();
    }

    void calculateResult() {
        average = (marks1 + marks2 + marks3) / 3.0;

        if (average >= 40)
            result = "PASS";
        else
            result = "FAIL";
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks1 + ", " + marks2 + ", " + marks3);
        System.out.println("Average: " + average);
        System.out.println("Result: " + result);
        System.out.println("---------------------------");
    }
}

// Main Portal Class
public class AcademicPortal {

    // Data Structures
    static ArrayList<Student> studentList = new ArrayList<>();
    static HashMap<Integer, Student> studentMap = new HashMap<>();

    // Add Student
    static void addStudent(Student s) {
        studentList.add(s);
        studentMap.put(s.rollNo, s);
    }

    // Search Student (HashMap → O(1))
    static void searchStudent(int roll) {
        if (studentMap.containsKey(roll)) {
            studentMap.get(roll).display();
        } else {
            System.out.println("Student Not Found");
        }
    }

    // Display All Students
    static void displayAll() {
        for (Student s : studentList) {
            s.display();
        }
    }

    // Sort Students by Average (Algorithm)
    static void sortByAverage() {
        studentList.sort((s1, s2) -> Double.compare(s2.average, s1.average));
        System.out.println("Students Sorted By Average Marks");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Academic Portal =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Display All Students");
            System.out.println("4. Sort by Average");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Roll No: ");
                    int roll = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Marks1: ");
                    int m1 = sc.nextInt();

                    System.out.print("Marks2: ");
                    int m2 = sc.nextInt();

                    System.out.print("Marks3: ");
                    int m3 = sc.nextInt();

                    Student s = new Student(roll, name, m1, m2, m3);
                    addStudent(s);

                    System.out.println("Student Added Successfully");
                    break;

                case 2:
                    System.out.print("Enter Roll No: ");
                    int r = sc.nextInt();
                    searchStudent(r);
                    break;

                case 3:
                    displayAll();
                    break;

                case 4:
                    sortByAverage();
                    displayAll();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}