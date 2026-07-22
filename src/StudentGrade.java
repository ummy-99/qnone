import java.util.Scanner;

public class StudentGrade {

    // Return method - determines and returns the grade
    static char getGrade(int marks) {
        if (marks >= 90 && marks <= 100) {
            return 'A';
        } else if (marks >= 80 && marks <= 89) {
            return 'B';
        } else if (marks >= 60 && marks <= 79) {
            return 'C';
        } else if (marks >= 40 && marks <= 59) {
            return 'D';
        } else if (marks >= 0 && marks <= 39) {
            return 'F';
        } else {
            return 'X'; // invalid marks
        }
    }

    // Void method - displays the grade
    static void displayGrade(int marks) {
        char grade = getGrade(marks);
        System.out.println("Marks: " + marks + " => Grade: " + grade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student marks: ");
        int marks = sc.nextInt();
        displayGrade(marks);
    }
}









































































