import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Simple Grade Calculator ===");
        System.out.print("How many modules/subjects? ");

        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Please enter a whole number: ");
        }
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Please enter a number greater than 0.");
            input.close();
            return;
        }

        double total = 0;

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter mark for subject " + i + " (0-100): ");

            while (!input.hasNextDouble()) {
                input.next();
                System.out.print("Please enter a number (0-100): ");
            }
            double mark = input.nextDouble();

            if (!(mark >= 0 && mark <= 100)) {
                System.out.println("Invalid mark. Enter a value between 0 and 100.");
                i--;
                continue;
            }

            total += mark;
            System.out.println("  Grade: " + getSymbol(mark));
        }

        double average = total / count;
        System.out.printf("%nAverage: %.2f%%%n", average);
        System.out.println("Overall Symbol: " + getSymbol(average));
        System.out.println("Status: " + (average >= 50 ? "Pass" : "Fail"));

        input.close();
    }

    private static String getSymbol(double mark) {
        if (mark >= 75) return "A (Distinction)";
        if (mark >= 70) return "B";
        if (mark >= 60) return "C";
        if (mark >= 50) return "D";
        return "F";
    }
}
