import java.util.Scanner;

/**
 * Instructions:
 * - Complete the WeeklyData.java class first.
 * - Use this App class to collect user input and test your WeeklyData methods.
 * - Follow all TODOs carefully.
 * - Do NOT hard-code values — use loops and method calls.
 */
public class App {

    public static void main(String[] args) {

        // -------------------------------------------------------------
        // TODO 1: Create a Scanner for user input
        // -------------------------------------------------------------
        Scanner scanner = new Scanner(System.in);

        // -------------------------------------------------------------
        // TODO 2: Give information about your program
        //         Ask the user about their goals (if applicable)
        // -------------------------------------------------------------
        System.out.println("Welcome to the Heart Rate Weekly Collector!");
        System.out.println("This program helps you track your heart rate throughout the week.");
        System.out.println("Please enter your resting heart rate (in beats per minute) for each day.\n");

        // -------------------------------------------------------------
        // TODO 3: Create an array to hold 7 days of data
        //         Use an appropriate data type (int or double)
        //         Name the array weekData
        // -------------------------------------------------------------
        double[] weekData = new double[7];

        // -------------------------------------------------------------
        // Ask for user's age
        // -------------------------------------------------------------
        int age = -1;
        while (age < 0) {
            System.out.print("Please enter your age: ");
            if (scanner.hasNextInt()) {
                age = scanner.nextInt();
                if (age < 0) {
                    System.out.println("Invalid input! Age cannot be negative. Please try again.");
                }
            } else {
                System.out.println("Invalid input! Please enter a valid number.");
                scanner.next();
            }
        }

        // -------------------------------------------------------------
        // Ask if user works out or does a sport
        // -------------------------------------------------------------
        scanner.nextLine(); // consume leftover newline
        String activity = "";
        while (activity.isEmpty()) {
            System.out.print("Do you regularly work out or play a sport? (yes/no): ");
            activity = scanner.nextLine().trim().toLowerCase();
            if (!activity.equals("yes") && !activity.equals("no")) {
                System.out.println("Please answer 'yes' or 'no'.");
                activity = "";
            }
        }

        // -------------------------------------------------------------
        // Collect heart rate data for each day
        // -------------------------------------------------------------
        for (int day = 0; day < 7; day++) {
            double heartRate = -1;
            while (heartRate < 0) {
                System.out.print("Enter heart rate for day " + (day + 1) + ": ");
                if (scanner.hasNextDouble()) {
                    heartRate = scanner.nextDouble();
                    if (heartRate < 0) {
                        System.out.println("Invalid input! Heart rate cannot be negative. Please try again.");
                    }
                } else {
                    System.out.println("Invalid input! Please enter a valid number.");
                    scanner.next();
                }
            }
            weekData[day] = heartRate;
        }

        // -------------------------------------------------------------
        // TODO 5: Create a WeeklyData object
        //         Pass the weekData array into the constructor
        // -------------------------------------------------------------
        WeeklyData data = new WeeklyData(weekData);

        // -------------------------------------------------------------
        // TODO 6: Display the results of the analysis
        //         Call methods from WeeklyData to display:
        //         - Total
        //         - Average
        //         - Minimum
        //         - Maximum
        //
        //         Use clear labels and formatted output if needed
        // -------------------------------------------------------------
        System.out.println("\n Weekly Heart Rate Analysis ");
        System.out.println("Total: " + data.getTotal() + " bpm");
        System.out.println("Average: " + String.format("%.2f", data.getAverage()) + " bpm");
        System.out.println("Minimum: " + data.getMin() + " bpm");
        System.out.println("Maximum: " + data.getMax() + " bpm");

        // -------------------------------------------------------------
        // TODO 7: Display the full week of data
        //         Use the toString() method from WeeklyData
        // -------------------------------------------------------------
        System.out.println("\n Full Week Data ");
        System.out.println(data.toString());

        // -------------------------------------------------------------
        // TODO 8: Give the user insights about their week
        //         --> "You need to drink more water next week!"
        //         --> "You were very hydrated this week!"
        //         --> etc.
        // -------------------------------------------------------------
        System.out.println("\n Heart Rate Insights ");
        double average = data.getAverage();
        double min = data.getMin();
        double max = data.getMax();
        
        if (average < 60) {
            System.out.println("Excellent! Your average resting heart rate is very healthy and low.");
        } else if (average <= 100) {
            System.out.println("Good! Your average resting heart rate is within the normal healthy range.");
        } else {
            System.out.println("Your average resting heart rate is elevated. Try relaxation techniques next week!");
        }
        
        if (max - min > 30) {
            System.out.println("Your heart rate varied significantly throughout the week. Try to maintain consistency!");
        } else {
            System.out.println("Your heart rate was fairly consistent throughout the week. Keep it up!");
        }

        // -------------------------------------------------------------
        // Heart Rate Abnormality Check
        // -------------------------------------------------------------
        // Reference: Typical resting heart rate ranges (bpm)
        // Children (6-15): 70-100
        // Adults (18+): 60-100
        // Athletes: 40-60 (can be lower)
        int minNormal = 60;
        int maxNormal = 100;
        if (age < 16) {
            minNormal = 70;
            maxNormal = 100;
        } else if (activity.equals("yes")) {
            minNormal = 40;
            maxNormal = 60;
        }

        boolean abnormalLow = min < minNormal;
        boolean abnormalHigh = max > maxNormal;

        System.out.println("\nAbnormal Heart Rate Check:");
        if (!abnormalLow && !abnormalHigh) {
            System.out.println("All your recorded heart rates are within the normal range for your age and activity level.");
        } else {
            if (abnormalLow) {
                System.out.println("Warning: At least one day's heart rate was below the normal range (" + minNormal + " bpm) for your profile.");
            }
            if (abnormalHigh) {
                System.out.println("Warning: At least one day's heart rate was above the normal range (" + maxNormal + " bpm) for your profile.");
            }
            System.out.println("If you are concerned, please consult a healthcare professional. ");
        }

    }
}

