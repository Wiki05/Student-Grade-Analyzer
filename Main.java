import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int n;
        while (true) {
            System.out.print("Enter number of subjects: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                sc.nextLine(); // clear buffer
                break;
            } else {
                System.out.println("Please enter a valid number!");
                sc.next();
            }
        }

        ArrayList<Subject> subjects = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.print("\nEnter subject " + i + " name: ");
            String subName = sc.nextLine();

            int mark;
            while (true) {
                System.out.print("Enter mark for " + subName + ": ");
                if (sc.hasNextInt()) {
                    mark = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    break;
                } else {
                    System.out.println("Please enter a valid mark (number)!");
                    sc.next();
                }
            }

            subjects.add(new Subject(subName, mark));
        }

        Student student = new Student(name, subjects);

        int total = GradeAnalyzer.getTotal(subjects);
        double avg = GradeAnalyzer.getAverage(subjects);
        int highest = GradeAnalyzer.getHighest(subjects);
        int lowest = GradeAnalyzer.getLowest(subjects);
        String grade = GradeAnalyzer.getGrade(avg);

        System.out.println("\n----- STUDENT REPORT -----");
        System.out.println("Name: " + student.getName());
        System.out.println("Subjects & Marks:");
        for (Subject s : subjects) {
            System.out.println("• " + s);
        }

        System.out.println("\nTotal: " + total);
        System.out.println("Average: " + avg);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);
        System.out.println("Grade: " + grade);
        sc.close();
    }
}
