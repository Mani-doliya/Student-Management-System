import java.util.*;

public class StudentManagementSystem {
    record Student(int rollNo, String name, double marks) {
        String getGrade() {
            return marks >= 90 ? "A+" : marks >= 80 ? "A" : marks >= 70 ? "B" :
                    marks >= 60 ? "C" : marks >= 50 ? "D" : "F";
        }
        void display() {
            System.out.printf("Roll: %d, Name: %s, Marks: %.2f, Grade: %s%n",
                    rollNo, name, marks, getGrade());
        }
    }

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Roll No: "); int roll = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: "); String name = sc.nextLine();
        System.out.print("Enter Marks: "); double marks = sc.nextDouble();
        students.add(new Student(roll, name, marks));
        System.out.println("1 Student added!\n");
    }

    static void displayAll() {
        if (students.isEmpty()) System.out.println("No students!\n");
        else students.forEach(Student::display);
    }

    static void showStats() {
        if (students.isEmpty()) { System.out.println("No data!\n"); return; }
        double total = 0, high = Double.MIN_VALUE, low = Double.MAX_VALUE;
        for (Student s : students) {
            total += s.marks();
            high = Math.max(high, s.marks());
            low = Math.min(low, s.marks());
        }
        System.out.printf("Avg: %.2f, High: %.2f, Low: %.2f%n%n",
                total / students.size(), high, low);
    }

    public static void main(String[] args) {
        int ch;
        do {
            System.out.println("1.Add  2.Display  3.Stats  4.Exit");
            System.out.print("Choice: ");
            ch = sc.nextInt();
            switch (ch) {
                case 1 -> addStudent();
                case 2 -> displayAll();
                case 3 -> showStats();
                case 4 -> System.out.println("Bye!");
                default -> System.out.println("Invalid!\n");
            }
        } while (ch != 4);
    }
}
