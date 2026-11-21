import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> studentNames = new ArrayList<>();
    static ArrayList<Integer> studentMarks = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    
    public static void addStudent() {

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        int mark;

        while (true) {

            System.out.print("Enter student marks (0-100): ");

            if (sc.hasNextInt()) {

                mark = sc.nextInt();
                sc.nextLine();

                if (mark >= 0 && mark <= 100) {
                    break;
                } else {
                    System.out.println("Invalid marks! Enter between 0 and 100.");
                }

            } else {

                System.out.println("Please enter a valid integer.");
                sc.nextLine();
            }
        }

        studentNames.add(name);
        studentMarks.add(mark);

        System.out.println("Student added successfully!");
    }

    
    public static double calculateAverage() {

        if (studentMarks.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (int mark : studentMarks) {
            total += mark;
        }

        return (double) total / studentMarks.size();
    }

   
    public static int findHighest() {

        int highest = studentMarks.get(0);

        for (int mark : studentMarks) {

            if (mark > highest) {
                highest = mark;
            }
        }

        return highest;
    }

    
    public static int findLowest() {

        int lowest = studentMarks.get(0);

        for (int mark : studentMarks) {

            if (mark < lowest) {
                lowest = mark;
            }
        }

        return lowest;
    }

    
    public static void displayReport() {

        if (studentMarks.isEmpty()) {
            System.out.println("\nNo student records available.");
            return;
        }

        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");

        System.out.printf("%-20s %-10s%n", "Student Name", "Marks");

        System.out.println("--------------------------------------------");

        for (int i = 0; i < studentNames.size(); i++) {

            System.out.printf("%-20s %-10d%n",
                    studentNames.get(i),
                    studentMarks.get(i));
        }

        System.out.println("--------------------------------------------");

        System.out.println("Total Students: " + studentMarks.size());

        System.out.printf("Average Marks: %.2f%n", calculateAverage());

        System.out.println("Highest Marks: " + findHighest());

        System.out.println("Lowest Marks: " + findLowest());

        System.out.println("============================================");
    }

    
    public static void main(String[] args) {

        int choice;

        System.out.println("======================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("======================================");

        do {

            System.out.println("\n1. Add Student");
            System.out.println("2. Display Student Report");
            System.out.println("3. Exit");

            System.out.print("\nEnter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Invalid choice! Enter a number.");
                sc.nextLine();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    displayReport();
                    break;

                case 3:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1, 2, or 3.");
            }

        } while (choice != 3);

        sc.close();
    }
}