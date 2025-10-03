import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of subjects: ");
        int numSubjects = sc.nextInt();

        double[] marks = new double[numSubjects];
        double totalMarks = 0;

    for (int i = 0; i < numSubjects; i++) {
        System.out.print("Enter the marks  " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextDouble();
            totalMarks += marks[i];
        }

        double averagePercentage = totalMarks / numSubjects;

        String grade;
        if (averagePercentage >= 90) {
            grade = "A++";
        } else if (averagePercentage >= 80) {
            grade = "A+";
        } else if (averagePercentage >= 70) {
            grade = "A";
        } else if (averagePercentage >= 60) {
            grade = "B++";
        } else if (averagePercentage >= 50) {
            grade = "B+";
        } else {
            grade = "B";
        }
         System.out.println("\n--- Result ---");
        System.out.println("Total Marks: " + totalMarks);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}# Task2
CODSOFT 
