import java.util.Scanner;

public class StudentGradeTracker {
    static class Student {
        String name;
        int rollNo;
        double[] marks;

        Student(String name, int rollNo, double[] marks) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks = marks;
        }

        double average() {
            double total = 0;
            for (double mark : marks) total += mark;
            return total / marks.length;
        }

        double highest() {
            double high = marks[0];
            for (double mark : marks) if (mark > high) high = mark;
            return high;
        }

        double lowest() {
            double low = marks[0];
            for (double mark : marks) if (mark < low) low = mark;
            return low;
        }

        String grade() {
            double avg = average();
            if (avg >= 90) return "A";
            if (avg >= 80) return "B";
            if (avg >= 70) return "C";
            if (avg >= 60) return "D";
            if (avg >= 50) return "E";
            return "F";
        }

        void display() {
            System.out.printf("%-8d %-20s %-10.2f %-10.2f %-10.2f %-8s%n",
                    rollNo, name, average(), highest(), lowest(), grade());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT GRADE TRACKER =====");
        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        sc.nextLine();

        if (count <= 0) {
            System.out.println("Number of students must be greater than zero.");
            sc.close();
            return;
        }

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine();

        if (subjects <= 0) {
            System.out.println("Number of subjects must be greater than zero.");
            sc.close();
            return;
        }

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\nEnter details for student " + (i + 1));
            System.out.print("Roll number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Student name: ");
            String name = sc.nextLine();

            double[] marks = new double[subjects];
            for (int j = 0; j < subjects; j++) {
                System.out.print("Mark in subject " + (j + 1) + " (0-100): ");
                marks[j] = sc.nextDouble();
                while (marks[j] < 0 || marks[j] > 100) {
                    System.out.print("Enter a mark between 0 and 100: ");
                    marks[j] = sc.nextDouble();
                }
            }
            sc.nextLine();
            students[i] = new Student(name, roll, marks);
        }

        System.out.println("\n================ STUDENT SUMMARY REPORT ================");
        System.out.printf("%-8s %-20s %-10s %-10s %-10s %-8s%n",
                "Roll No", "Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("---------------------------------------------------------");

        for (Student student : students) student.display();

        Student topStudent = students[0];
        for (Student student : students) {
            if (student.average() > topStudent.average()) topStudent = student;
        }
        System.out.println("\nTop performer: " + topStudent.name
                + " (Average: " + String.format("%.2f", topStudent.average()) + ")");
        sc.close();
    }
}
