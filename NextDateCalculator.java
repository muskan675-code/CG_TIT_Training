import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Take input
        System.out.print("Enter Date: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int daysInMonth;

        // Check number of days in the month
        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        }

        else if (month == 2) {

            // Check leap year
            if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
                daysInMonth = 29;
            }
            else {
                daysInMonth = 28;
            }
        }

        else {
            daysInMonth = 31;
        }

        // Calculate next day
        day = day + 1;

        // Check month rollover
        if (day > daysInMonth) {
            day = 1;
            month = month + 1;
        }

        // Check year rollover
        if (month > 12) {
            month = 1;
            year = year + 1;
        }

        // Display next date
        System.out.printf("Next Date:", day, month, year);

        sc.close();
    }
}