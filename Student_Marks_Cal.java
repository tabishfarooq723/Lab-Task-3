import java.util.Scanner;

public class Student_Marks_Cal {
    private int total;
    private double average;

    public void totalMarks(int m1, int m2, int m3) {
        total = m1 + m2 + m3;
    }

    public double averageMarks() {
        average = total / 3.0;
        return average;
    }

    public char grade(double avg) {
        if (avg >= 85) {
            return 'A';
        } else if (avg >= 70) {
            return 'B';
        } else if (avg >= 50) {
            return 'C';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student_Marks_Cal calculator = new Student_Marks_Cal();

        System.out.print("Enter marks for Subject 1: ");
        int m1 = scanner.nextInt();
        System.out.print("Enter marks for Subject 2: ");
        int m2 = scanner.nextInt();
        System.out.print("Enter marks for Subject 3: ");
        int m3 = scanner.nextInt();

        calculator.totalMarks(m1, m2, m3);
        double avg = calculator.averageMarks();
        char grade = calculator.grade(avg);

        System.out.println("Total Marks = " + calculator.total);
        System.out.println("Average Marks = " + avg);
        System.out.println("Grade = " + grade);
    }
}
